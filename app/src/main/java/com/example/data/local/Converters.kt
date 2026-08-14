package com.example.data.local

import androidx.room.TypeConverter
import com.example.data.model.*
import com.squareup.moshi.Moshi
import com.squareup.moshi.Types
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory

class Converters {
    private val moshi: Moshi = Moshi.Builder()
        .add(KotlinJsonAdapterFactory())
        .build()

    @TypeConverter
    fun fromScriptSection(value: ScriptSection?): String {
        if (value == null) return ""
        val adapter = moshi.adapter(ScriptSection::class.java)
        return adapter.toJson(value)
    }

    @TypeConverter
    fun toScriptSection(value: String?): ScriptSection {
        if (value.isNullOrEmpty()) return ScriptSection()
        return try {
            moshi.adapter(ScriptSection::class.java).fromJson(value) ?: ScriptSection()
        } catch (e: Exception) {
            ScriptSection()
        }
    }

    @TypeConverter
    fun fromThumbnailConcept(value: ThumbnailConcept?): String {
        if (value == null) return ""
        return moshi.adapter(ThumbnailConcept::class.java).toJson(value)
    }

    @TypeConverter
    fun toThumbnailConcept(value: String?): ThumbnailConcept {
        if (value.isNullOrEmpty()) return ThumbnailConcept()
        return try {
            moshi.adapter(ThumbnailConcept::class.java).fromJson(value) ?: ThumbnailConcept()
        } catch (e: Exception) {
            ThumbnailConcept()
        }
    }

    @TypeConverter
    fun fromTopicIdeaList(value: List<TopicIdea>?): String {
        if (value == null) return "[]"
        val type = Types.newParameterizedType(List::class.java, TopicIdea::class.java)
        return moshi.adapter<List<TopicIdea>>(type).toJson(value)
    }

    @TypeConverter
    fun toTopicIdeaList(value: String?): List<TopicIdea> {
        if (value.isNullOrEmpty()) return emptyList()
        return try {
            val type = Types.newParameterizedType(List::class.java, TopicIdea::class.java)
            moshi.adapter<List<TopicIdea>>(type).fromJson(value) ?: emptyList()
        } catch (e: Exception) {
            emptyList()
        }
    }

    @TypeConverter
    fun fromTitleOptionList(value: List<TitleOption>?): String {
        if (value == null) return "[]"
        val type = Types.newParameterizedType(List::class.java, TitleOption::class.java)
        return moshi.adapter<List<TitleOption>>(type).toJson(value)
    }

    @TypeConverter
    fun toTitleOptionList(value: String?): List<TitleOption> {
        if (value.isNullOrEmpty()) return emptyList()
        return try {
            val type = Types.newParameterizedType(List::class.java, TitleOption::class.java)
            moshi.adapter<List<TitleOption>>(type).fromJson(value) ?: emptyList()
        } catch (e: Exception) {
            emptyList()
        }
    }

    @TypeConverter
    fun fromStoryCharacterList(value: List<StoryCharacter>?): String {
        if (value == null) return "[]"
        val type = Types.newParameterizedType(List::class.java, StoryCharacter::class.java)
        return moshi.adapter<List<StoryCharacter>>(type).toJson(value)
    }

    @TypeConverter
    fun toStoryCharacterList(value: String?): List<StoryCharacter> {
        if (value.isNullOrEmpty()) return emptyList()
        return try {
            val type = Types.newParameterizedType(List::class.java, StoryCharacter::class.java)
            moshi.adapter<List<StoryCharacter>>(type).fromJson(value) ?: emptyList()
        } catch (e: Exception) {
            emptyList()
        }
    }

    @TypeConverter
    fun fromStorySceneList(value: List<StoryScene>?): String {
        if (value == null) return "[]"
        val type = Types.newParameterizedType(List::class.java, StoryScene::class.java)
        return moshi.adapter<List<StoryScene>>(type).toJson(value)
    }

    @TypeConverter
    fun toStorySceneList(value: String?): List<StoryScene> {
        if (value.isNullOrEmpty()) return emptyList()
        return try {
            val type = Types.newParameterizedType(List::class.java, StoryScene::class.java)
            moshi.adapter<List<StoryScene>>(type).fromJson(value) ?: emptyList()
        } catch (e: Exception) {
            emptyList()
        }
    }

    @TypeConverter
    fun fromStoryboardFrameList(value: List<StoryboardFrame>?): String {
        if (value == null) return "[]"
        val type = Types.newParameterizedType(List::class.java, StoryboardFrame::class.java)
        return moshi.adapter<List<StoryboardFrame>>(type).toJson(value)
    }

    @TypeConverter
    fun toStoryboardFrameList(value: String?): List<StoryboardFrame> {
        if (value.isNullOrEmpty()) return emptyList()
        return try {
            val type = Types.newParameterizedType(List::class.java, StoryboardFrame::class.java)
            moshi.adapter<List<StoryboardFrame>>(type).fromJson(value) ?: emptyList()
        } catch (e: Exception) {
            emptyList()
        }
    }

    @TypeConverter
    fun fromVideoPromptList(value: List<VideoPrompt>?): String {
        if (value == null) return "[]"
        val type = Types.newParameterizedType(List::class.java, VideoPrompt::class.java)
        return moshi.adapter<List<VideoPrompt>>(type).toJson(value)
    }

    @TypeConverter
    fun toVideoPromptList(value: String?): List<VideoPrompt> {
        if (value.isNullOrEmpty()) return emptyList()
        return try {
            val type = Types.newParameterizedType(List::class.java, VideoPrompt::class.java)
            moshi.adapter<List<VideoPrompt>>(type).fromJson(value) ?: emptyList()
        } catch (e: Exception) {
            emptyList()
        }
    }

    @TypeConverter
    fun fromStringList(value: List<String>?): String {
        if (value == null) return "[]"
        val type = Types.newParameterizedType(List::class.java, String::class.java)
        return moshi.adapter<List<String>>(type).toJson(value)
    }

    @TypeConverter
    fun toStringList(value: String?): List<String> {
        if (value.isNullOrEmpty()) return emptyList()
        return try {
            val type = Types.newParameterizedType(List::class.java, String::class.java)
            moshi.adapter<List<String>>(type).fromJson(value) ?: emptyList()
        } catch (e: Exception) {
            emptyList()
        }
    }
}
