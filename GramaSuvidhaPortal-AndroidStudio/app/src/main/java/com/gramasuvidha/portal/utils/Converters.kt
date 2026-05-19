package com.gramasuvidha.portal.utils

import androidx.room.TypeConverter
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.gramasuvidha.portal.data.remote.model.TimelineUpdate

class Converters {
    private val gson = Gson()

    @TypeConverter
    fun fromTimelineUpdateList(timelineUpdates: List<TimelineUpdate>): String {
        return gson.toJson(timelineUpdates)
    }

    @TypeConverter
    fun toTimelineUpdateList(timelineUpdatesJson: String): List<TimelineUpdate> {
        val type = object : TypeToken<List<TimelineUpdate>>() {}.type
        return gson.fromJson(timelineUpdatesJson, type) ?: emptyList()
    }
}
