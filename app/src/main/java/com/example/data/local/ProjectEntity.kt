package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.data.model.*

@Entity(tableName = "projects")
data class ProjectEntity(
    @PrimaryKey val id: String,
    val name: String,
    val niche: String,
    val topic: String,
    val selectedTitle: String,
    val durationMinutes: Int,
    val videoRatio: String,
    val language: String,
    val languageStyle: String,
    val animationStyle: String,
    val targetAudience: String,
    val tone: String,
    val script: ScriptSection,
    val topicIdeas: List<TopicIdea>,
    val titleOptions: List<TitleOption>,
    val characters: List<StoryCharacter>,
    val scenes: List<StoryScene>,
    val storyboardFrames: List<StoryboardFrame>,
    val videoPrompts: List<VideoPrompt>,
    val thumbnail: ThumbnailConcept,
    val description: String,
    val hashtags: List<String>,
    val status: String,
    val progress: Int,
    val createdAt: Long,
    val updatedAt: Long
) {
    fun toDomainModel(): Project {
        return Project(
            id = id,
            name = name,
            niche = niche,
            topic = topic,
            selectedTitle = selectedTitle,
            durationMinutes = durationMinutes,
            videoRatio = videoRatio,
            language = language,
            languageStyle = languageStyle,
            animationStyle = animationStyle,
            targetAudience = targetAudience,
            tone = tone,
            script = script,
            topicIdeas = topicIdeas,
            titleOptions = titleOptions,
            characters = characters,
            scenes = scenes,
            storyboardFrames = storyboardFrames,
            videoPrompts = videoPrompts,
            thumbnail = thumbnail,
            description = description,
            hashtags = hashtags,
            status = status,
            progress = progress,
            createdAt = createdAt,
            updatedAt = updatedAt
        )
    }

    companion object {
        fun fromDomainModel(project: Project): ProjectEntity {
            return ProjectEntity(
                id = project.id,
                name = project.name,
                niche = project.niche,
                topic = project.topic,
                selectedTitle = project.selectedTitle,
                durationMinutes = project.durationMinutes,
                videoRatio = project.videoRatio,
                language = project.language,
                languageStyle = project.languageStyle,
                animationStyle = project.animationStyle,
                targetAudience = project.targetAudience,
                tone = project.tone,
                script = project.script,
                topicIdeas = project.topicIdeas,
                titleOptions = project.titleOptions,
                characters = project.characters,
                scenes = project.scenes,
                storyboardFrames = project.storyboardFrames,
                videoPrompts = project.videoPrompts,
                thumbnail = project.thumbnail,
                description = project.description,
                hashtags = project.hashtags,
                status = project.status,
                progress = project.progress,
                createdAt = project.createdAt,
                updatedAt = project.updatedAt
            )
        }
    }
}
