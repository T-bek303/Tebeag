package com.example.data.model

import java.util.UUID

data class TopicIdea(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val hook: String,
    val targetAudience: String,
    val curiosityScore: Int = 90,
    val ctrPotential: Int = 88,
    val evergreenScore: Int = 92,
    val viralPotential: Int = 85,
    val searchPotential: Int = 87,
    val competitionLevel: String = "Medium", // Low, Medium, High
    val isFavorite: Boolean = false
)

data class TitleOption(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val category: String = "Curiosity", // Curiosity, Fear, Surprise, Contrarian, Educational, Storytelling, Documentary, List, Question, Mystery
    val ctrScore: Int = 92,
    val curiosityScore: Int = 94,
    val emotionalScore: Int = 86,
    val seoScore: Int = 89,
    val isBestRecommendation: Boolean = false
)

data class StoryCharacter(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val age: String,
    val gender: String,
    val appearance: String,
    val clothing: String,
    val personality: String,
    val occupation: String,
    val background: String,
    val artStyle: String = "Cinematic Realistic",
    val visualDna: String = "",
    val consistencyPrompt: String = "",
    val imagePrompt: String = ""
)

data class StoryScene(
    val id: String = UUID.randomUUID().toString(),
    val sceneNumber: Int,
    val sceneTitle: String,
    val durationSeconds: Int = 15,
    val narration: String,
    val visualDescription: String,
    val characterName: String = "None / Narrator",
    val location: String = "Interior Studio",
    val timeOfDay: String = "Night",
    val cameraShot: String = "Medium Shot",
    val cameraMovement: String = "Slow Push-In",
    val lighting: String = "Dramatic High Contrast",
    val mood: String = "Intense / Investigative",
    val props: String = "Documents, charts, glowing screens",
    val background: String = "Dark minimalist financial office",
    val transition: String = "Seamless Cut"
)

data class StoryboardFrame(
    val id: String = UUID.randomUUID().toString(),
    val frameNumber: Int,
    val sceneNumber: Int,
    val shotType: String = "Wide Shot (WS)",
    val cameraAngle: String = "Eye Level",
    val characterPosition: String = "Center Screen",
    val environment: String = "Modern Trading Floor",
    val action: String = "Subject analyzing fluctuating financial graphs",
    val lighting: String = "Cold blue key light with warm rim glow",
    val mood: String = "Tense & Suspenseful",
    val visualContinuity: String = "Matches Scene visual DNA",
    val promptMidjourney: String = "",
    val promptFlux: String = "",
    val promptDallE: String = ""
)

data class VideoPrompt(
    val id: String = UUID.randomUUID().toString(),
    val sceneNumber: Int,
    val promptText: String,
    val cameraMovement: String = "Slow cinematic dolly forward",
    val lens: String = "35mm anamorphic lens, f/2.0 aperture",
    val lighting: String = "Volumetric ambient fog with directional rim light",
    val motion: String = "Subtle cinematic motion, 24fps",
    val atmosphere: String = "Investigative documentary aesthetic",
    val duration: String = "5 seconds",
    val aspectRatio: String = "16:9",
    val targetEngine: String = "Veo / Runway Gen-3 / Sora"
)

data class ThumbnailConcept(
    val conceptTitle: String = "The Shocking Truth",
    val mainSubject: String = "Stressed middle-aged professional holding empty retirement ledger",
    val background: String = "Fading Wall Street stock ticker and crumbling gold coins",
    val composition: String = "Rule of thirds, left-aligned subject, high contrast right text space",
    val textOverlay: String = "SAVING WRONG?!",
    val colorDirection: String = "Neon red and warning amber on deep charcoal",
    val lighting: String = "Split lighting with dramatic backlight",
    val facialExpression: String = "Disbelief and urgent realization",
    val ctrStrategy: String = "High curiosity open-loop + emotional financial vulnerability",
    val imageGenerationPrompt: String = "",
    val style: String = "Finance Documentary"
)

data class ScriptSection(
    val hook: String = "",
    val introduction: String = "",
    val mainStory: String = "",
    val transitions: String = "",
    val climax: String = "",
    val conclusion: String = "",
    val callToAction: String = ""
)

data class Project(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val niche: String = "Personal Finance",
    val topic: String = "",
    val selectedTitle: String = "",
    val durationMinutes: Int = 15,
    val videoRatio: String = "16:9", // 16:9, 9:16
    val language: String = "English",
    val languageStyle: String = "Cinematic Documentary",
    val animationStyle: String = "Documentary",
    val targetAudience: String = "Finance & Wealth Seekers",
    val tone: String = "Investigative, educational, suspenseful",
    val script: ScriptSection = ScriptSection(),
    val topicIdeas: List<TopicIdea> = emptyList(),
    val titleOptions: List<TitleOption> = emptyList(),
    val characters: List<StoryCharacter> = emptyList(),
    val scenes: List<StoryScene> = emptyList(),
    val storyboardFrames: List<StoryboardFrame> = emptyList(),
    val videoPrompts: List<VideoPrompt> = emptyList(),
    val thumbnail: ThumbnailConcept = ThumbnailConcept(),
    val description: String = "",
    val hashtags: List<String> = emptyList(),
    val status: String = "Draft", // Draft, Generated, Completed
    val progress: Int = 100,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)

data class AppStudioSettings(
    val defaultAiProvider: String = "Gemini AI Engine",
    val customApiKey: String = "",
    val defaultNiche: String = "Personal Finance",
    val defaultDuration: Int = 15,
    val defaultRatio: String = "16:9",
    val defaultLanguage: String = "English",
    val defaultStyle: String = "Cinematic Documentary",
    val defaultAnimation: String = "Documentary",
    val isDarkMode: Boolean = true,
    val autoSaveEnabled: Boolean = true,
    val exportFormat: String = "Markdown"
)
