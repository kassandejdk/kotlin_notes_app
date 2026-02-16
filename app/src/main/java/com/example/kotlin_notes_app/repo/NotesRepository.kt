package com.example.kotlin_notes_app.repo

import com.example.kotlin_notes_app.data.NoteDao
import com.example.kotlin_notes_app.data.NoteEntity
import kotlinx.coroutines.flow.Flow

class NotesRepository (private val dao: NoteDao){

    fun observeAll(): Flow<List<NoteEntity>> = dao.observeAll()

    suspend fun add(title: String, body: String){
        val now = System.currentTimeMillis()
        dao.insert(
            NoteEntity(
                title = title.trim(),
                body = body.trim(),
                updatedAt = now
            )
        )
    }
    suspend fun update(note: NoteEntity, title: String, body: String){
        dao.update(
            note.copy(
                title = title.trim(),
                body = body.trim(),
                updatedAt = System.currentTimeMillis()
            )
        )
    }

    suspend fun delete(note: NoteEntity) = dao.delete(note)

}