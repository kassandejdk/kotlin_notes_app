package com.example.kotlin_notes_app.vm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kotlin_notes_app.data.NoteEntity
import com.example.kotlin_notes_app.repo.NotesRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class NotesUiState(
    val notes: List<NoteEntity> = emptyList(),
    val showEditor: Boolean = false,
    val editing: NoteEntity? = null,
    val title: String = "",
    val body: String = ""
)

class NotesViewModel(private val repo: NotesRepository): ViewModel(){

    private val _state = MutableStateFlow(NotesUiState())
    val state: StateFlow<NotesUiState> = _state.asStateFlow()

    init {
        viewModelScope.launch{
            repo.observeAll().collect { list ->
                _state.update { it.copy(notes = list)}
            }
        }
    }

    fun openNew() = _state.update { it.copy(showEditor = true, editing = null, title = "", body= "")}

    fun openEdit(note: NoteEntity) =
        _state.update { it.copy(showEditor = true, editing = note, title = note.title, body = note.body)}

    fun closeEditor() = _state.update { it.copy(showEditor = false) }

    fun onTitleChange (v: String) = _state.update{ it.copy(title = v)}

    fun onBodyChange(v: String) = _state.update { it.copy(body = v)}

    fun save() = viewModelScope.launch{
        val s = _state.value
        val t = s.title.trim()
        val b = s.body.trim()

        if (t.isBlank() && b.isBlank()){
            closeEditor()
            return@launch
        }

        val editing = s.editing
        if (editing == null) repo.add(t,b) else repo.update(editing, t, b)

        _state.update { it.copy(showEditor = false, editing = null, title = "", body = "")}
    }

    fun delete(note: NoteEntity) = viewModelScope.launch { repo.delete(note) }
}

