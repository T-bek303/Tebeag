package com.example.ui

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.ai.AiService
import com.example.data.ai.GeminiAiService
import com.example.data.ai.ScriptRefineMode
import com.example.data.i18n.AppLanguage
import com.example.data.i18n.AppStrings
import com.example.data.local.AppDatabase
import com.example.data.model.*
import com.example.data.repository.ProjectRepository
import com.example.data.sample.SampleProjectProvider
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.UUID

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val prefs = application.getSharedPreferences("tebeag_prefs", Context.MODE_PRIVATE)
    private val repository: ProjectRepository
    private val aiService: AiService = GeminiAiService()

    private val _currentLanguage = MutableStateFlow(
        AppLanguage.fromCode(prefs.getString("app_lang", "id") ?: "id")
    )
    val currentLanguage: StateFlow<AppLanguage> = _currentLanguage.asStateFlow()

    val strings: StateFlow<AppStrings.StringsDefinition> = _currentLanguage.map { lang ->
        AppStrings.get(lang)
    }.stateIn(
        viewModelScope,
        SharingStarted.Eagerly,
        AppStrings.get(_currentLanguage.value)
    )

    private val _projects = MutableStateFlow<List<Project>>(emptyList())
    val projects: StateFlow<List<Project>> = _projects.asStateFlow()

    private val _activeProject = MutableStateFlow<Project?>(null)
    val activeProject: StateFlow<Project?> = _activeProject.asStateFlow()

    private val _currentRoute = MutableStateFlow("dashboard")
    val currentRoute: StateFlow<String> = _currentRoute.asStateFlow()

    private val _wizardInitialNiche = MutableStateFlow("Personal Finance")
    val wizardInitialNiche: StateFlow<String> = _wizardInitialNiche.asStateFlow()

    private val _isGenerating = MutableStateFlow(false)
    val isGenerating: StateFlow<Boolean> = _isGenerating.asStateFlow()

    private val _generationStatus = MutableStateFlow("")
    val generationStatus: StateFlow<String> = _generationStatus.asStateFlow()

    init {
        val db = AppDatabase.getInstance(application)
        repository = ProjectRepository(db.projectDao())

        viewModelScope.launch {
            repository.ensureInitialData()
            repository.allProjects.collectLatest { list ->
                _projects.value = list
                // If active project is open, keep it in sync
                val current = _activeProject.value
                if (current != null) {
                    val updated = list.find { it.id == current.id }
                    if (updated != null) {
                        _activeProject.value = updated
                    }
                }
            }
        }
    }

    fun setLanguage(language: AppLanguage) {
        _currentLanguage.value = language
        prefs.edit().putString("app_lang", language.code).apply()
    }

    fun toggleLanguage() {
        val next = if (_currentLanguage.value == AppLanguage.INDONESIAN) {
            AppLanguage.ENGLISH
        } else {
            AppLanguage.INDONESIAN
        }
        setLanguage(next)
    }

    fun navigateTo(route: String) {
        _currentRoute.value = route
    }

    fun startWizard(niche: String = "Personal Finance") {
        _wizardInitialNiche.value = niche
        _currentRoute.value = "wizard"
    }

    fun openProject(project: Project) {
        _activeProject.value = project
        _currentRoute.value = "studio"
    }

    fun closeStudio() {
        _activeProject.value = null
        _currentRoute.value = "dashboard"
    }

    fun updateProject(project: Project) {
        _activeProject.value = project
        viewModelScope.launch {
            repository.saveProject(project)
        }
    }

    fun duplicateProject(project: Project) {
        viewModelScope.launch {
            val dup = repository.duplicateProject(project)
            _activeProject.value = dup
            _currentRoute.value = "studio"
        }
    }

    fun deleteProject(id: String) {
        viewModelScope.launch {
            repository.deleteProject(id)
            if (_activeProject.value?.id == id) {
                _activeProject.value = null
                _currentRoute.value = "dashboard"
            }
        }
    }

    fun resetSampleData() {
        viewModelScope.launch {
            val sampleEn = SampleProjectProvider.createSampleProject()
            val sampleId = SampleProjectProvider.createIndonesianSampleProject()
            repository.saveProject(sampleEn)
            repository.saveProject(sampleId)
        }
    }

    fun createProjectWithAi(
        niche: String,
        topic: String,
        targetAudience: String,
        videoRatio: String,
        durationMinutes: Int,
        tone: String,
        characterName: String,
        characterDescription: String,
        language: String = if (_currentLanguage.value == AppLanguage.INDONESIAN) "Indonesian" else "English"
    ) {
        viewModelScope.launch {
            _isGenerating.value = true
            val isIndonesian = language.contains("Indo", ignoreCase = true)
            _generationStatus.value = if (isIndonesian) "Merumuskan sudut pandang viral..." else "Formulating viral angles..."

            try {
                // 1. Topic Ideas & Titles
                val titleOptions = aiService.generateTitles(topic, niche)
                val primaryTitle = titleOptions.firstOrNull()?.title ?: topic

                // 2. Script
                _generationStatus.value = if (isIndonesian) "Menulis naskah sinematik..." else "Writing cinematic script..."
                val script = aiService.generateScript(
                    topic = topic,
                    title = primaryTitle,
                    niche = niche,
                    durationMinutes = durationMinutes,
                    language = language,
                    languageStyle = tone,
                    animationStyle = "Documentary"
                )

                // 3. Characters
                _generationStatus.value = if (isIndonesian) "Menyusun DNA visual karakter..." else "Engineering character visual DNA..."
                val defaultCharName = if (isIndonesian) "Arya Pratama" else "Julian Sterling"
                val defaultCharDesc = if (isIndonesian) "Pria presenter 36 tahun berpakaian formal modern, berwibawa dan tajam" else "Cinematic host with sharp focus and dark blazer"
                
                val characters = listOf(
                    StoryCharacter(
                        id = UUID.randomUUID().toString(),
                        name = characterName.ifBlank { defaultCharName },
                        age = "36",
                        gender = "Neutral",
                        appearance = characterDescription.ifBlank { defaultCharDesc },
                        clothing = if (isIndonesian) "Blazer modern dan kemeja rapi" else "Professional modern attire",
                        personality = if (isIndonesian) "Analitis, artikulatif, dan percaya diri" else "Insightful, articulate, and authoritative",
                        occupation = if (isIndonesian) "Host / Presenter Utama" else "Lead Host / Presenter",
                        background = "Specialist in $niche",
                        artStyle = "Photorealistic Documentary",
                        visualDna = characterDescription.ifBlank { defaultCharDesc },
                        consistencyPrompt = "cinematic portrait of ${characterName.ifBlank { defaultCharName }}, ${characterDescription.ifBlank { defaultCharDesc }}, 8k resolution, photorealistic studio lighting",
                        imagePrompt = "Cinematic frame of ${characterName.ifBlank { defaultCharName }} in modern production studio, 8k"
                    )
                )

                // 4. Scenes
                _generationStatus.value = if (isIndonesian) "Menyusun rincian adegan & voiceover..." else "Breaking down scenes and shot types..."
                val scenes = aiService.generateScenes(
                    title = primaryTitle,
                    script = script,
                    animationStyle = "Documentary",
                    characters = characters
                )

                // 5. Storyboard Frames & Video Prompts
                _generationStatus.value = if (isIndonesian) "Membuat prompt Midjourney & Veo..." else "Generating Midjourney & Veo prompts..."
                val frames = aiService.generateStoryboardFrames(scenes, characters, "Documentary")
                val videoPrompts = aiService.generateVideoPrompts(scenes, videoRatio)

                // 6. Thumbnail & SEO
                val thumb = aiService.generateThumbnailConcept(primaryTitle, topic, niche, "Documentary")
                val (desc, tags) = aiService.generateDescriptionAndHashtags(primaryTitle, niche, script, language)

                val newProject = Project(
                    id = UUID.randomUUID().toString(),
                    name = primaryTitle,
                    niche = niche,
                    topic = topic,
                    selectedTitle = primaryTitle,
                    durationMinutes = durationMinutes,
                    videoRatio = videoRatio,
                    language = language,
                    languageStyle = tone,
                    animationStyle = "Documentary",
                    targetAudience = targetAudience,
                    tone = tone,
                    script = script,
                    titleOptions = titleOptions,
                    characters = characters,
                    scenes = scenes,
                    storyboardFrames = frames,
                    videoPrompts = videoPrompts,
                    thumbnail = thumb,
                    description = desc,
                    hashtags = tags,
                    status = "Completed",
                    progress = 100
                )

                repository.saveProject(newProject)
                _activeProject.value = newProject
                _currentRoute.value = "studio"
            } catch (e: Exception) {
                // Fallback project
                val baseSample = if (isIndonesian) {
                    SampleProjectProvider.createIndonesianSampleProject()
                } else {
                    SampleProjectProvider.createSampleProject()
                }
                val fallback = baseSample.copy(
                    id = UUID.randomUUID().toString(),
                    name = topic.ifBlank { if (isIndonesian) "Masa Depan $niche" else "The Future of $niche" },
                    niche = niche,
                    selectedTitle = topic.ifBlank { if (isIndonesian) "Masa Depan $niche" else "The Future of $niche" },
                    durationMinutes = durationMinutes,
                    videoRatio = videoRatio,
                    language = language
                )
                repository.saveProject(fallback)
                _activeProject.value = fallback
                _currentRoute.value = "studio"
            } finally {
                _isGenerating.value = false
                _generationStatus.value = ""
            }
        }
    }

    fun runStandaloneTool(
        toolType: String,
        input: String,
        onResult: (String) -> Unit
    ) {
        val isIndo = _currentLanguage.value == AppLanguage.INDONESIAN
        viewModelScope.launch {
            when {
                toolType.contains("Hook", ignoreCase = true) -> {
                    val result = if (isIndo) {
                        """
                            🔥 3 Hook YouTube Retensi Tinggi:
                            
                            1. [Hook Rasa Penasaran - 0:00 - 0:15]:
                            "Perhatikan angka ini baik-baik. Selama 20 tahun, 99% orang mempercayai hal yang sebenarnya bertolak belakang dengan data riil. Namun tepat di laporan ini..."
                            
                            2. [Hook Urgensi & Peringatan]:
                            "Jika Anda memiliki keterkaitan dengan $input, hentikan apa yang sedang Anda lakukan. Karena perubahan aturan baru tahun ini bisa melenyapkan 40% hasil Anda."
                            
                            3. [Hook Paradoks Kontradiktif]:
                            "Cara tercepat untuk gagal dalam $input adalah mengikuti apa yang dikatakan semua orang. Hari ini kita bongkar ilusi matematikanya."
                        """.trimIndent()
                    } else {
                        """
                            🔥 3 High-Retention YouTube Hooks:
                            
                            1. [Curiosity Hook - 0:00 - 0:15]:
                            "Look at this number closely. For 20 years, 99% of people believed the exact opposite of what the data actually shows. But right here in this report..."
                            
                            2. [Fear & Urgency Hook]:
                            "If you have money invested in $input, stop what you're doing. Because a quiet rule change taking effect this year could wipe out 40% of your expected returns."
                            
                            3. [Contrarian Paradox Hook]:
                            "The fastest way to fail with $input is doing what every guru tells you to do. Today, we expose the mathematical illusion."
                        """.trimIndent()
                    }
                    onResult(result)
                }
                toolType.contains("Title", ignoreCase = true) || toolType.contains("Judul", ignoreCase = true) -> {
                    val titles = aiService.generateTitles(input, "General")
                    val result = titles.joinToString("\n\n") {
                        "⭐ [CTR ${it.ctrScore}% - ${it.category}]:\n${it.title}"
                    }
                    onResult(result)
                }
                toolType.contains("Midjourney", ignoreCase = true) || toolType.contains("Prompt", ignoreCase = true) -> {
                    val result = """
                        Cinematic film still of $input, shot on Arri Alexa 65 with 35mm anamorphic lens, chiaroscuro lighting with warm amber rim light, subtle atmospheric volumetric fog, hyper-detailed textures, 8k resolution, color graded in Davinci Resolve --ar 16:9 --style raw --v 6.1
                    """.trimIndent()
                    onResult(result)
                }
                else -> {
                    val refined = aiService.refineScript(
                        ScriptSection(hook = input, mainStory = input),
                        ScriptRefineMode.MORE_CINEMATIC
                    )
                    val header = if (isIndo) "🎬 VERSI SINEMATIK DIPEROLEH:" else "🎬 POLISHED CINEMATIC VERSION:"
                    onResult("$header\n\n${refined.hook}\n\n${refined.transitions}")
                }
            }
        }
    }
}
