package com.example.data.ai

import com.example.data.model.*

interface AiService {
    suspend fun generateTopicIdeas(niche: String, language: String = "English"): List<TopicIdea>
    suspend fun generateTitles(topic: String, niche: String, language: String = "English"): List<TitleOption>
    suspend fun generateScript(
        topic: String,
        title: String,
        niche: String,
        durationMinutes: Int,
        language: String,
        languageStyle: String,
        animationStyle: String
    ): ScriptSection
    suspend fun refineScript(currentScript: ScriptSection, mode: ScriptRefineMode): ScriptSection
    suspend fun generateCharacters(topic: String, niche: String, animationStyle: String): List<StoryCharacter>
    suspend fun generateScenes(
        title: String,
        script: ScriptSection,
        animationStyle: String,
        characters: List<StoryCharacter>
    ): List<StoryScene>
    suspend fun generateStoryboardFrames(
        scenes: List<StoryScene>,
        characters: List<StoryCharacter>,
        style: String
    ): List<StoryboardFrame>
    suspend fun generateVideoPrompts(
        scenes: List<StoryScene>,
        ratio: String
    ): List<VideoPrompt>
    suspend fun generateThumbnailConcept(
        title: String,
        topic: String,
        niche: String,
        style: String
    ): ThumbnailConcept
    suspend fun generateDescriptionAndHashtags(
        title: String,
        niche: String,
        script: ScriptSection,
        language: String
    ): Pair<String, List<String>>
}

enum class ScriptRefineMode {
    MORE_EMOTIONAL,
    MORE_CINEMATIC,
    MORE_CONCISE,
    EXPAND,
    REGENERATE
}
