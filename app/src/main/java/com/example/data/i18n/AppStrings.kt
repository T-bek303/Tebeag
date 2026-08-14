package com.example.data.i18n

object AppStrings {

    fun get(lang: AppLanguage = AppLanguage.INDONESIAN): StringsDefinition {
        return when (lang) {
            AppLanguage.ENGLISH -> EnglishStrings
            AppLanguage.INDONESIAN -> IndonesianStrings
        }
    }

    interface StringsDefinition {
        // App Identity & Header
        val appName: String
        val appSubtitle: String
        val languageSelectorTitle: String
        val languageSelectorDesc: String
        val activeLanguage: String

        // Bottom Navigation
        val navHome: String
        val navDashboard: String
        val navProjects: String
        val navCreate: String
        val navTools: String
        val navSettings: String

        // Dashboard
        val welcomeGreeting: String
        val createYourNext: String
        val story: String
        val heroTitle: String
        val heroHighlight: String
        val heroSubtitle: String
        val createNewProject: String
        val createStoryCta: String
        val statTotalScripts: String
        val statScenesGenerated: String
        val statActiveProjects: String
        val statAvgRetention: String
        val statWeekly: String
        val statRetentionTag: String
        val studioPresetsTitle: String
        val highRetentionBadge: String
        val quickPresetsTitle: String
        val quickPresetsSubtitle: String
        val recentProjectsTitle: String
        val viewAll: String
        val noProjectsYet: String
        val noProjectsDesc: String
        val noProjectsSubtitle: String
        val createFirstProject: String
        val statusCompleted: String
        val statusDraft: String

        // Project List
        val projectsTitle: String
        fun projectsSubtitle(count: Int): String
        val newProjectShort: String
        val allProjectsTitle: String
        val allProjectsSubtitle: String
        val searchPlaceholder: String
        val filterAll: String
        val noMatchingProjects: String
        val noMatchingProjectsDesc: String
        val openStudio: String
        val duplicate: String
        val delete: String
        val confirmDelete: String
        val deleteMessage: String
        val cancel: String

        // Project Wizard
        val wizardTitle: String
        fun wizardStepLabel(current: Int, total: Int): String
        val wizardStep1Title: String
        val wizardStep1Subtitle: String
        val wizardStep2Title: String
        val wizardStep2Subtitle: String
        val wizardStep3Title: String
        val wizardStep3Subtitle: String
        val contentNiche: String
        val selectNiche: String
        val aspectRatioAndDuration: String
        val videoAspectRatio: String
        val targetVideoDuration: String
        val targetDuration: String
        val minutes: String
        val videoTopicOptional: String
        val enterTopic: String
        val topicPlaceholder: String
        val storytellingTone: String
        val narrativeTone: String
        val targetAudience: String
        val audiencePlaceholder: String
        val leadCharacterName: String
        val characterVisualDna: String
        val generationLanguage: String
        val characterDnaTitle: String
        val characterNameLabel: String
        val characterNamePlaceholder: String
        val characterVisualLabel: String
        val characterVisualPlaceholder: String
        val wizardContinue: String
        val wizardBack: String
        val nextStep: String
        val backStep: String
        val generateFullStoryboard: String
        val generateStoryboard: String
        val generatingStatus: String
        val generatingTitle: String

        // Project Studio
        val tabOverview: String
        val tabTitles: String
        val tabScript: String
        val tabScenes: String
        val tabStoryboard: String
        val tabVideoPrompts: String
        val tabCharacters: String
        val tabThumbnail: String
        val tabSeo: String
        val exportPackage: String
        val copyAllBundle: String
        val activeTitle: String
        val projectMetadata: String
        val retentionHook: String
        val fullScriptCta: String
        val sceneBreakdown: String
        val visualAction: String
        val voiceoverNarration: String
        val aiImagePromptsTitle: String
        val videoAiPromptsTitle: String
        val characterDnaSubtitle: String
        val thumbnailBlueprint: String
        val hookOverlayText: String
        val visualComposition: String
        val facialExpression: String
        val seoDescription: String
        val highCtrHashtags: String
        val copiedToClipboard: String
        val copySuccess: String
        val exportApkTitle: String
        val exportApkDesc: String
        val exportApkPath: String
        val exportApkHowTo: String
        val exportMarkdownTab: String
        val exportJsonTab: String
        val exportApkTab: String
        val copyApkPath: String
        val apkBuildReady: String
        val apkBuildCardTitle: String
        val apkBuildCardDesc: String

        // Quick Tools
        val toolsTitle: String
        val toolsSubtitle: String
        val quickToolsTitle: String
        val quickToolsSubtitle: String
        val toolHookGenerator: String
        val toolTitleOptimizer: String
        val toolMidjourneyPrompt: String
        val toolScriptDoctor: String
        val inputPromptLabel: String
        val inputPromptPlaceholder: String
        val generateWithAi: String
        val generateToolCta: String
        val toolOutputTitle: String

        // Settings
        val settingsTitle: String
        val settingsSubtitle: String
        val aiEngineStatus: String
        val aiEngineActive: String
        val defaultsTitle: String
        val defaultRatio: String
        val autoSave: String
        val autoSaveDesc: String
        val localStorageTitle: String
        val localStorageDesc: String
        val reloadSampleData: String
        val reloadSuccess: String
        val appVersion: String
    }

    object EnglishStrings : StringsDefinition {
        override val appName = "Tebeag"
        override val appSubtitle = "Storyboard"
        override val languageSelectorTitle = "App Language"
        override val languageSelectorDesc = "Choose your preferred language for the interface and generation"
        override val activeLanguage = "Active Language"

        override val navHome = "Home"
        override val navDashboard = "Dashboard"
        override val navProjects = "Projects"
        override val navCreate = "Create"
        override val navTools = "Tools"
        override val navSettings = "Settings"

        override val welcomeGreeting = "WELCOME TO TEBEAG STUDIO"
        override val createYourNext = "Create Your Next"
        override val story = "Viral Story"
        override val heroTitle = "Create Your Next"
        override val heroHighlight = "Viral Story"
        override val heroSubtitle = "Cinematic scripts, Midjourney shots, Veo motion prompts & high-retention hooks engineered in seconds."
        override val createNewProject = "Create New Project"
        override val createStoryCta = "Create New Storyboard"
        override val statTotalScripts = "Total Scripts"
        override val statScenesGenerated = "Scenes Generated"
        override val statActiveProjects = "Active Projects"
        override val statAvgRetention = "Avg Retention"
        override val statWeekly = "Weekly"
        override val statRetentionTag = "Target 70%+"
        override val studioPresetsTitle = "Studio Quick Presets"
        override val highRetentionBadge = "HIGH RETENTION"
        override val quickPresetsTitle = "Quick Creation Presets"
        override val quickPresetsSubtitle = "Tap a viral niche to launch the AI storyboard generator."
        override val recentProjectsTitle = "Recent Projects"
        override val viewAll = "View All"
        override val noProjectsYet = "No storyboards found"
        override val noProjectsDesc = "Start by creating a new AI-generated project storyboard."
        override val noProjectsSubtitle = "Start your first viral YouTube documentary or short."
        override val createFirstProject = "Create First Project"
        override val statusCompleted = "Completed"
        override val statusDraft = "Draft"

        override val projectsTitle = "Projects Library"
        override fun projectsSubtitle(count: Int) = "$count total storyboards & scripts"
        override val newProjectShort = "New"
        override val allProjectsTitle = "My Storyboards"
        override val allProjectsSubtitle = "Manage, duplicate, and export your video projects."
        override val searchPlaceholder = "Search projects, niches, topics..."
        override val filterAll = "All"
        override val noMatchingProjects = "No matching projects found"
        override val noMatchingProjectsDesc = "Try a different search keyword or clear your filters."
        override val openStudio = "Open Studio"
        override val duplicate = "Duplicate"
        override val delete = "Delete"
        override val confirmDelete = "Delete Storyboard?"
        override val deleteMessage = "This action will remove this storyboard from local storage."
        override val cancel = "Cancel"

        override val wizardTitle = "AI STORYBOARD WIZARD"
        override fun wizardStepLabel(current: Int, total: Int) = "Step $current/$total"
        override val wizardStep1Title = "1. Choose Niche & Format"
        override val wizardStep1Subtitle = "Select your target audience niche and YouTube layout."
        override val wizardStep2Title = "2. Tone & Narrative Voice"
        override val wizardStep2Subtitle = "Configure the pacing, storytelling angle, and emotional depth."
        override val wizardStep3Title = "3. Character DNA & Visual Consistency"
        override val wizardStep3Subtitle = "Anchor your AI storyboard with high visual consistency across all frames."
        override val contentNiche = "Content Niche"
        override val selectNiche = "Select Video Niche"
        override val aspectRatioAndDuration = "Aspect Ratio & Duration"
        override val videoAspectRatio = "Video Aspect Ratio"
        override val targetVideoDuration = "Target Video Duration"
        override val targetDuration = "Target Duration"
        override val minutes = "Min"
        override val videoTopicOptional = "Video Topic or Core Idea (Optional)"
        override val enterTopic = "Specific Topic / Angle (Optional)"
        override val topicPlaceholder = "e.g. Why the $1 Million 401(k) is a Mathematical Trap"
        override val storytellingTone = "Storytelling Tone"
        override val narrativeTone = "Narrative Tone & Style"
        override val targetAudience = "Target Audience"
        override val audiencePlaceholder = "e.g. Young professionals, curious investors, YouTube viewers"
        override val leadCharacterName = "Lead Character Name"
        override val characterVisualDna = "Visual Appearance DNA & Wardrobe"
        override val generationLanguage = "Script & Storyboard Language"
        override val characterDnaTitle = "Character & Presenter DNA"
        override val characterNameLabel = "Host / Character Name"
        override val characterNamePlaceholder = "e.g. Julian Sterling"
        override val characterVisualLabel = "Visual DNA & Consistency Prompt"
        override val characterVisualPlaceholder = "e.g. 38yo articulate host in dark navy linen jacket, sharp eye focus, photoreal studio lighting"
        override val wizardContinue = "Continue"
        override val wizardBack = "Back"
        override val nextStep = "Continue"
        override val backStep = "Back"
        override val generateFullStoryboard = "Generate Full Storyboard"
        override val generateStoryboard = "Generate Full Storyboard"
        override val generatingStatus = "Generating with AI..."
        override val generatingTitle = "AI Director at Work..."

        override val tabOverview = "Overview"
        override val tabTitles = "Titles"
        override val tabScript = "Script"
        override val tabScenes = "Scenes"
        override val tabStoryboard = "Storyboard"
        override val tabVideoPrompts = "Video Prompts"
        override val tabCharacters = "Characters"
        override val tabThumbnail = "Thumbnail"
        override val tabSeo = "SEO & Tags"
        override val exportPackage = "Export"
        override val copyAllBundle = "Copy Full Bundle"
        override val activeTitle = "Active YouTube Title"
        override val projectMetadata = "Project Metadata"
        override val retentionHook = "Retention Hook (0:00 - 0:15)"
        override val fullScriptCta = "Copy Script"
        override val sceneBreakdown = "Scene Breakdown"
        override val visualAction = "Visual Action:"
        override val voiceoverNarration = "Narration / Voiceover:"
        override val aiImagePromptsTitle = "AI Image Prompts (Midjourney / Flux)"
        override val videoAiPromptsTitle = "Video AI Prompts (Veo / Runway / Sora)"
        override val characterDnaSubtitle = "Character DNA & Consistency Engine"
        override val thumbnailBlueprint = "YouTube Thumbnail Blueprint"
        override val hookOverlayText = "Hook Text Overlay (3-4 Words):"
        override val visualComposition = "Visual Composition:"
        override val facialExpression = "Facial Expression & Emotion:"
        override val seoDescription = "YouTube Video Description"
        override val highCtrHashtags = "High-CTR Hashtags & Tags"
        override val copiedToClipboard = "Copied to clipboard!"
        override val copySuccess = "Copied to clipboard!"
        override val exportApkTitle = "APK Package & Build Outputs"
        override val exportApkDesc = "The Android debug APK has been compiled and generated directly in your project files."
        override val exportApkPath = "app/build/outputs/apk/debug/app-debug.apk"
        override val exportApkHowTo = "You can download this APK directly from the AI Studio Settings menu (Download APK / Export Project) or access the build file above."
        override val exportMarkdownTab = "Markdown Bundle"
        override val exportJsonTab = "JSON Backup"
        override val exportApkTab = "APK & Build"
        override val copyApkPath = "Copy APK Path"
        override val apkBuildReady = "APK Build Ready"
        override val apkBuildCardTitle = "Android APK Package (app-debug.apk)"
        override val apkBuildCardDesc = "Debug APK build is ready in project build outputs. Ready for installation or device testing."

        override val toolsTitle = "AI Quick Tools"
        override val toolsSubtitle = "Instant generation tools for creators and editors."
        override val quickToolsTitle = "AI Quick Tools"
        override val quickToolsSubtitle = "Instant generation tools for video creators and editors."
        override val toolHookGenerator = "Hook Generator"
        override val toolTitleOptimizer = "Title Optimizer"
        override val toolMidjourneyPrompt = "Midjourney Prompt"
        override val toolScriptDoctor = "Script Doctor"
        override val inputPromptLabel = "Enter Topic or Concept:"
        override val inputPromptPlaceholder = "e.g. Artificial intelligence replacing software engineers"
        override val generateWithAi = "Generate with AI"
        override val generateToolCta = "Generate Result"
        override val toolOutputTitle = "Generated Output"

        override val settingsTitle = "Studio Settings"
        override val settingsSubtitle = "Configure language preferences, AI engine, defaults, and local data."
        override val aiEngineStatus = "Gemini 2.5 Flash Engine"
        override val aiEngineActive = "ACTIVE"
        override val defaultsTitle = "Defaults & Preferences"
        override val defaultRatio = "Default Aspect Ratio"
        override val autoSave = "Auto-Save Storyboards"
        override val autoSaveDesc = "Instantly sync to local Room DB"
        override val localStorageTitle = "Local Storage & Data"
        override val localStorageDesc = "TebeagStoryboard uses offline-first Room database storage. You can reload sample projects if you'd like to test the studio."
        override val reloadSampleData = "Reload Sample Viral Storyboards"
        override val reloadSuccess = "Sample projects reloaded!"
        override val appVersion = "Version 1.2.0 (Frosted Studio Edition)"
    }

    object IndonesianStrings : StringsDefinition {
        override val appName = "Tebeag"
        override val appSubtitle = "Storyboard"
        override val languageSelectorTitle = "Bahasa Aplikasi"
        override val languageSelectorDesc = "Pilih bahasa untuk tampilan antarmuka dan pembuatan naskah/storyboard"
        override val activeLanguage = "Bahasa Aktif"

        override val navHome = "Beranda"
        override val navDashboard = "Dasbor"
        override val navProjects = "Proyek"
        override val navCreate = "Buat"
        override val navTools = "Alat AI"
        override val navSettings = "Pengaturan"

        override val welcomeGreeting = "SELAMAT DATANG DI TEBEAG STUDIO"
        override val createYourNext = "Buat Cerita & Video"
        override val story = "Viral Berikutnya"
        override val heroTitle = "Buat Cerita & Video"
        override val heroHighlight = "Viral Berikutnya"
        override val heroSubtitle = "Naskah sinematik, visual Midjourney, prompt video Veo & hook retensi tinggi dibuat dalam hitungan detik."
        override val createNewProject = "Buat Proyek Baru"
        override val createStoryCta = "Buat Storyboard Baru"
        override val statTotalScripts = "Total Naskah"
        override val statScenesGenerated = "Adegan Dibuat"
        override val statActiveProjects = "Proyek Aktif"
        override val statAvgRetention = "Rata-rata Retensi"
        override val statWeekly = "Mingguan"
        override val statRetentionTag = "Target 70%+"
        override val studioPresetsTitle = "Preset Cepat Studio"
        override val highRetentionBadge = "RETENSI TINGGI"
        override val quickPresetsTitle = "Pilihan Niche Populer"
        override val quickPresetsSubtitle = "Ketuk kategori untuk meluncurkan generator storyboard AI."
        override val recentProjectsTitle = "Proyek Terbaru"
        override val viewAll = "Lihat Semua"
        override val noProjectsYet = "Belum ada storyboard"
        override val noProjectsDesc = "Mulai dengan membuat proyek naskah dan storyboard baru menggunakan AI."
        override val noProjectsSubtitle = "Mulai buat dokumenter atau video pendek pertama Anda."
        override val createFirstProject = "Buat Proyek Pertama"
        override val statusCompleted = "Selesai"
        override val statusDraft = "Draf"

        override val projectsTitle = "Koleksi Storyboard"
        override fun projectsSubtitle(count: Int) = "$count total storyboard & naskah"
        override val newProjectShort = "Baru"
        override val allProjectsTitle = "Koleksi Storyboard"
        override val allProjectsSubtitle = "Kelola, duplikasi, dan ekspor proyek video Anda."
        override val searchPlaceholder = "Cari judul, niche, atau topik video..."
        override val filterAll = "Semua"
        override val noMatchingProjects = "Tidak ada proyek yang cocok"
        override val noMatchingProjectsDesc = "Coba kata kunci pencarian lain atau bersihkan filter."
        override val openStudio = "Buka Studio"
        override val duplicate = "Duplikasi"
        override val delete = "Hapus"
        override val confirmDelete = "Hapus Storyboard?"
        override val deleteMessage = "Tindakan ini akan menghapus storyboard dari memori lokal perangkat."
        override val cancel = "Batal"

        override val wizardTitle = "WIZARD STORYBOARD AI"
        override fun wizardStepLabel(current: Int, total: Int) = "Langkah $current/$total"
        override val wizardStep1Title = "1. Pilih Niche & Format"
        override val wizardStep1Subtitle = "Tentukan kategori target audiens dan orientasi format YouTube Anda."
        override val wizardStep2Title = "2. Tone & Gaya Narasi"
        override val wizardStep2Subtitle = "Atur tempo penceritaan, sudut pandang emosional, dan target audiens."
        override val wizardStep3Title = "3. DNA Karakter & Konsistensi Visual"
        override val wizardStep3Subtitle = "Jaga konsistensi visual tokoh utama di seluruh frame storyboard AI."
        override val contentNiche = "Kategori Konten (Niche)"
        override val selectNiche = "Pilih Niche Video"
        override val aspectRatioAndDuration = "Rasio Layar & Durasi"
        override val videoAspectRatio = "Rasio Layar Video"
        override val targetVideoDuration = "Target Durasi Video"
        override val targetDuration = "Target Durasi"
        override val minutes = "Menit"
        override val videoTopicOptional = "Topik Video atau Ide Inti (Opsional)"
        override val enterTopic = "Topik / Sudut Pandang Khusus (Opsional)"
        override val topicPlaceholder = "misal: Mengapa Menabung 1 Miliar di Usia Muda adalah Ilusi Matematika"
        override val storytellingTone = "Tone & Gaya Penceritaan"
        override val narrativeTone = "Gaya Bahasa & Tone Narasi"
        override val targetAudience = "Target Audiens"
        override val audiencePlaceholder = "misal: Profesional muda, investor pemula, penonton YouTube"
        override val leadCharacterName = "Nama Tokoh / Presenter Utama"
        override val characterVisualDna = "Ciri Visual & Busana Tokoh"
        override val generationLanguage = "Bahasa Naskah & Storyboard"
        override val characterDnaTitle = "Karakter & DNA Presenter"
        override val characterNameLabel = "Nama Host / Tokoh Utama"
        override val characterNamePlaceholder = "misal: Julian Sterling / Arya Pratama"
        override val characterVisualLabel = "Deskripsi Visual & Ciri Khas"
        override val characterVisualPlaceholder = "misal: Pria 35 tahun berjas navy modern, tatapan tajam berwibawa, pencahayaan studio sinematik"
        override val wizardContinue = "Lanjutkan"
        override val wizardBack = "Kembali"
        override val nextStep = "Lanjutkan"
        override val backStep = "Kembali"
        override val generateFullStoryboard = "Buat Storyboard Lengkap"
        override val generateStoryboard = "Buat Storyboard Lengkap"
        override val generatingStatus = "AI Sedang Membuat Storyboard..."
        override val generatingTitle = "Sutradara AI Sedang Meracik..."

        override val tabOverview = "Ringkasan"
        override val tabTitles = "Pilihan Judul"
        override val tabScript = "Naskah Video"
        override val tabScenes = "Daftar Adegan"
        override val tabStoryboard = "Storyboard"
        override val tabVideoPrompts = "Prompt Video AI"
        override val tabCharacters = "Karakter"
        override val tabThumbnail = "Thumbnail"
        override val tabSeo = "SEO & Tag"
        override val exportPackage = "Ekspor"
        override val copyAllBundle = "Salin Paket Lengkap"
        override val activeTitle = "Judul Video YouTube Aktif"
        override val projectMetadata = "Informasi Proyek"
        override val retentionHook = "Hook Pembuka (0:00 - 0:15)"
        override val fullScriptCta = "Salin Naskah"
        override val sceneBreakdown = "Rincian Adegan"
        override val visualAction = "Aksi Visual:"
        override val voiceoverNarration = "Narasi / Voiceover:"
        override val aiImagePromptsTitle = "Prompt Gambar AI (Midjourney / Flux)"
        override val videoAiPromptsTitle = "Prompt Video AI (Veo / Runway / Sora)"
        override val characterDnaSubtitle = "Karakter DNA & Konsistensi Visual"
        override val thumbnailBlueprint = "Konsep Thumbnail YouTube"
        override val hookOverlayText = "Teks Thumbnail (3-4 Kata):"
        override val visualComposition = "Komposisi Visual:"
        override val facialExpression = "Ekspresi Wajah & Emosi:"
        override val seoDescription = "Deskripsi Video YouTube"
        override val highCtrHashtags = "Hashtag & Tag Populer"
        override val copiedToClipboard = "Tersalin ke clipboard!"
        override val copySuccess = "Tersalin ke clipboard!"
        override val exportApkTitle = "Paket APK & Hasil Build"
        override val exportApkDesc = "File APK debug Android telah berhasil dikompilasi dan digenerate langsung di dalam berkas proyek."
        override val exportApkPath = "app/build/outputs/apk/debug/app-debug.apk"
        override val exportApkHowTo = "Anda dapat mengunduh APK ini langsung dari menu Pengaturan AI Studio (Download APK / Export Project) atau mengakses path berkas build di atas."
        override val exportMarkdownTab = "Paket Markdown"
        override val exportJsonTab = "Cadangan JSON"
        override val exportApkTab = "APK & Build"
        override val copyApkPath = "Salin Path APK"
        override val apkBuildReady = "APK Siap Diunduh"
        override val apkBuildCardTitle = "Paket Android APK (app-debug.apk)"
        override val apkBuildCardDesc = "Build debug APK siap digunakan di direktori output proyek untuk pengujian di perangkat."

        override val toolsTitle = "Alat AI Cepat"
        override val toolsSubtitle = "Generator instan untuk kreator konten dan editor video."
        override val quickToolsTitle = "Alat AI Cepat"
        override val quickToolsSubtitle = "Generator instan untuk kreator konten dan editor video."
        override val toolHookGenerator = "Generator Hook Viral"
        override val toolTitleOptimizer = "Pengoptimal Judul"
        override val toolMidjourneyPrompt = "Prompt Midjourney"
        override val toolScriptDoctor = "Pemoles Naskah"
        override val inputPromptLabel = "Masukkan Topik atau Konsep:"
        override val inputPromptPlaceholder = "misal: Kecerdasan buatan menggantikan programmer di 2026"
        override val generateWithAi = "Buat dengan AI"
        override val generateToolCta = "Hasilkan Sekarang"
        override val toolOutputTitle = "Hasil AI"

        override val settingsTitle = "Pengaturan Studio"
        override val settingsSubtitle = "Atur preferensi bahasa, model AI, nilai default, dan data lokal."
        override val aiEngineStatus = "Mesin Gemini 2.5 Flash"
        override val aiEngineActive = "AKTIF"
        override val defaultsTitle = "Preferensi & Default"
        override val defaultRatio = "Rasio Video Default"
        override val autoSave = "Simpan Otomatis"
        override val autoSaveDesc = "Sinkronkan otomatis ke database Room lokal"
        override val localStorageTitle = "Penyimpanan & Data Lokal"
        override val localStorageDesc = "TebeagStoryboard menggunakan penyimpanan offline Room. Anda dapat memuat ulang data sampel jika ingin menguji fitur studio."
        override val reloadSampleData = "Muat Ulang Data Sampel Viral"
        override val reloadSuccess = "Data sampel berhasil dimuat ulang!"
        override val appVersion = "Versi 1.2.0 (Frosted Studio Edition)"
    }
}
