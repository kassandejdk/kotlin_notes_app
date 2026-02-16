package com.example.kotlin_notes_app.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [NoteEntity::class], version = 1)
abstract class NotesDb : RoomDatabase(){
    abstract fun noteDao(): NoteDao
}