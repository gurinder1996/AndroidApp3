package com.louiserennick.touchdownapp.data.local

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object JsonUtils {
    inline fun <reified T> loadListFromAsset(context: Context, fileName: String): List<T> {
        val json = context.assets.open(fileName).bufferedReader().use { it.readText() }
        val type = object : TypeToken<List<T>>() {}.type
        return Gson().fromJson(json, type)
    }
}