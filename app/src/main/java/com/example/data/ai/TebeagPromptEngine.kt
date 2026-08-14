package com.example.data.ai

import com.example.data.model.*

object TebeagPromptEngine {

    val PRESET_NICHES = listOf(
        "Personal Finance",
        "Investing & Wealth",
        "Stock Market",
        "Economics & Macro",
        "Business Strategy",
        "Financial Freedom & FIRE",
        "Real Estate Investing",
        "Cryptocurrency & Web3",
        "Banking & Debt Crisis",
        "Artificial Intelligence",
        "Future Technology",
        "Human Psychology",
        "World History",
        "Documentary Deep-Dives",
        "Science & Cosmos",
        "Self Improvement",
        "Luxury & High Society",
        "Geopolitics & Power",
        "True Mystery & Espionage",
        "US Retirement Crisis"
    )

    val PRESET_LANGUAGES = listOf(
        "English",
        "Indonesian",
        "Spanish",
        "Portuguese",
        "French",
        "German",
        "Italian",
        "Japanese",
        "Korean",
        "Mandarin Chinese"
    )

    val PRESET_LANGUAGE_STYLES = listOf(
        "Cinematic Documentary",
        "Professional & Authoritative",
        "Investigative & Revealing",
        "Emotional & Moving",
        "Persuasive & High-Impact",
        "Educational & Structured",
        "Storytelling & Narrative",
        "Dramatic & Suspenseful",
        "Casual & Conversational",
        "Vox Explainer Style"
    )

    val PRESET_ANIMATION_STYLES = listOf(
        "Cinematic Documentary",
        "Documentary Archival",
        "Vox Style Motion Graphics",
        "Whiteboard Explainer",
        "2D Vector Animation",
        "3D Realistic Render",
        "Minimalist Kinetic Typography",
        "Infographic & Data Viz",
        "AI Cinematic Realistic",
        "Dark Moody Film Noir"
    )

    fun buildTopicIdeasPrompt(niche: String, targetAudience: String, language: String): String {
        return """
            You are the Lead Creative Director of Tebeag AI Video Studio.
            Generate 20 high-performing, viral, curiosity-driven YouTube video ideas for:
            Niche: $niche
            Target Audience: $targetAudience
            Language: $language
            
            Prioritize emotional tension, curiosity loops, contrarian truths, and evergreen searchability.
            Output as a structured list.
        """.trimIndent()
    }

    fun buildTitlesPrompt(topic: String, niche: String, style: String, language: String): String {
        return """
            You are a YouTube CTR & Title Optimization Expert.
            Generate 10 high-CTR, curiosity-driven video titles for:
            Topic: $topic
            Niche: $niche
            Style: $style
            Language: $language
            
            Categories to include: Contrarian, Fear, Surprise, Curiosity, Educational, Storytelling, Documentary, Mystery, Question, List.
            Highlight the #1 best recommended title.
        """.trimIndent()
    }

    fun buildScriptPrompt(
        topic: String,
        title: String,
        niche: String,
        durationMinutes: Int,
        language: String,
        languageStyle: String,
        animationStyle: String
    ): String {
        val estimatedWords = durationMinutes * 135
        return """
            You are a Master Documentary Scriptwriter for YouTube.
            Write a complete, highly-engaging video script for:
            Title: $title
            Topic: $topic
            Niche: $niche
            Target Duration: $durationMinutes minutes (Approx. $estimatedWords words)
            Language: $language
            Language Style: $languageStyle
            Visual/Animation Style: $animationStyle
            
            Structure required:
            1. Opening Hook (First 5-30 seconds - must be gripping)
            2. Introduction
            3. Main Story Chapters (with continuous curiosity loops and pacing)
            4. Transitions
            5. Climax (The core breakthrough insight)
            6. Conclusion
            7. Strong Call-to-Action (CTA)
        """.trimIndent()
    }

    fun buildCharacterPrompt(
        characterName: String,
        role: String,
        projectContext: String,
        artStyle: String
    ): String {
        return """
            Create an in-depth visual and psychological character profile for:
            Name: $characterName
            Role/Occupation: $role
            Project Context: $projectContext
            Art Style: $artStyle
            
            Provide:
            - Age & Gender
            - Detailed Facial & Physical Appearance
            - Signature Clothing & Accessories
            - Core Personality & Demeanor
            - Backstory
            - Character Consistency DNA Prompt (for AI image generators like Midjourney / Flux)
            - Direct Photorealistic Image Prompt
        """.trimIndent()
    }

    fun buildScenesPrompt(
        script: ScriptSection,
        title: String,
        animationStyle: String,
        characters: List<StoryCharacter>
    ): String {
        val charList = characters.joinToString { it.name }
        return """
            You are a Senior Film Director. Break down this YouTube documentary script into structured visual scenes.
            Title: $title
            Animation/Visual Style: $animationStyle
            Available Characters: ${if (charList.isEmpty()) "Narrator / Visuals" else charList}
            
            For each scene provide:
            - Scene Number & Title
            - Duration in seconds
            - Narration slice
            - Visual Action Description
            - Character involved
            - Location & Time
            - Camera Shot (Close-up, Medium, Wide, Over-the-shoulder, etc.)
            - Camera Movement (Push-in, Dolly, Pan, Tracking, Orbit, etc.)
            - Lighting & Color Mood
            - Props & Background
            - Scene Transition
        """.trimIndent()
    }

    fun buildStoryboardPrompt(
        scene: StoryScene,
        style: String,
        characterDna: String
    ): String {
        return """
            Generate detailed Storyboard frame prompts for Scene #${scene.sceneNumber}: ${scene.sceneTitle}.
            Visual Description: ${scene.visualDescription}
            Camera: ${scene.cameraShot}, ${scene.cameraMovement}
            Lighting: ${scene.lighting}
            Mood: ${scene.mood}
            Style: $style
            Character DNA: $characterDna
            
            Provide:
            - Shot composition & camera angle
            - Midjourney v6.1 prompt (with --ar 16:9)
            - Flux.1 prompt
            - DALL-E 3 prompt
        """.trimIndent()
    }

    fun buildVideoPrompt(
        scene: StoryScene,
        ratio: String
    ): String {
        return """
            Generate an AI Video Prompt optimized for text-to-video engines (Veo 3.1 / Runway Gen-3 / Sora / Luma Dream Machine) for:
            Scene: #${scene.sceneNumber} ${scene.sceneTitle}
            Visual: ${scene.visualDescription}
            Camera Movement: ${scene.cameraMovement}
            Aspect Ratio: $ratio
        """.trimIndent()
    }

    fun buildThumbnailPrompt(
        title: String,
        topic: String,
        niche: String,
        style: String
    ): String {
        return """
            You are a World-Class YouTube Thumbnail Designer.
            Design a high-CTR (Click-Through-Rate) thumbnail concept for:
            Title: $title
            Topic: $topic
            Niche: $niche
            Style: $style
            
            Provide:
            - Concept Title & Visual Metaphor
            - Main Subject & Facial Expression
            - Background Environment
            - Composition & Layout Rule
            - Text Overlay (3-4 words max, high contrast)
            - Color Direction & Split Lighting
            - Psychology/CTR Strategy
            - Complete Midjourney / Flux prompt
        """.trimIndent()
    }

    fun buildDescriptionAndHashtagsPrompt(
        title: String,
        niche: String,
        scriptSummary: String,
        language: String
    ): String {
        return """
            Generate an SEO-optimized YouTube video description with timestamps, key takeaway bullets, engagement hooks, disclaimers, and 10 targeted hashtags for:
            Title: $title
            Niche: $niche
            Language: $language
        """.trimIndent()
    }
}
