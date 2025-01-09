package com.example.movie.data.shared

import android.content.Context
import android.content.SharedPreferences
import android.media.MediaParser.TrackData
import com.example.movie.data.dto.MovieDto
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

const val PRACTICUM_EXAMPLE_PREFERENCES = "practicum_example_preferences"
const val FACTS_LIST_KEY = "FACTS_LIST_KEY"

class SharedManager(private val sharedPreferences: SharedPreferences) {


    fun saveMovieList(trackList: List<MovieDto>) {
        val createJsonFromFactsList = Gson().toJson(trackList)
        sharedPreferences.edit()
            .putString(FACTS_LIST_KEY, createJsonFromFactsList)
            .apply()
    }

    fun getMovieDtoList(): List<MovieDto> {
        val json = sharedPreferences.getString(FACTS_LIST_KEY, null)
        return if (json != null) {
            val itemType = object : TypeToken<ArrayList<TrackData>>() {}.type
            Gson().fromJson<ArrayList<MovieDto>>(json, itemType)
        } else {
            emptyList()
        }
    }

    fun removeMovieList() {
        sharedPreferences.edit()
            .remove(FACTS_LIST_KEY)
            .apply()
    }
}