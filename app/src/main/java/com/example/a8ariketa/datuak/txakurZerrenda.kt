package com.example.a8ariketa.datuak

import android.content.Context
import kotlinx.serialization.json.Json

class txakurZerrenda {
    fun datuakKargatu(context : Context) : List<Txakurra>{
        return try {
            val jsonString = context.assets.open("txakurrak.json").
            bufferedReader().use { it.readText()}
            Json { ignoreUnknownKeys = true }
                .decodeFromString<List<Txakurra>>(jsonString)

        } catch (e: Exception){
            e.printStackTrace()
            emptyList()
        }
    }
}