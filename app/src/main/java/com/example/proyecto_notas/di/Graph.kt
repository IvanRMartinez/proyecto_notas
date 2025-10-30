package com.example.proyecto_notas.di

import android.content.Context
import androidx.room.Room
import com.example.proyecto_notas.data.local.AppDatabase

object Graph {
    lateinit var database: AppDatabase
        private set

    fun provide(context: Context) {
        database = Room.databaseBuilder(context, AppDatabase::class.java, "notas_database.db").build()
    }
}
