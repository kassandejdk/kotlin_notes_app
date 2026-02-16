package com.example.kotlin_notes_app.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.lazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.kotlin_notes_app.data.NoteEntity
import com.example.kotlin_notes_app.vm.NotesViewModel

@Composable
fun NotesScreen(vm: NotesViewModel, modifier: Modifier = Modifier){
    Scaffold(
        modifier = modifier.fillMaxSize(),
        floatingActionButton = {
            FloatingActionButton(onClick = vm::openNew){
                Icon(Icons.filled.Add, contentDescription = "Add")
            }
        }
    ) {
        inner ->
        Box(Modifier.fillMaxSize().padding(inner).padding(16.dp)){
            if(state.notes.isEmpty()){
                OutlinedCard(Modifier.align(Alignment.Center)){
                    Column(Modifier.padding(16.dp)){
                        Text("No notes yet", style = MaterialTheme.typography.titleMedium)
                        Text("Tap + to create your first note.")
                    }
                }
            } else{
                LazyColumn(verticalArrangement = Arrangement.spaceBy(10.dp)){
                    items(state.notes, key = {it.id}) { note ->
                        NoteRow(
                            note = note,
                            onClick = { vm.openEdit(note) },
                            onDelete = { vm.delete(note) }
                        )
                    }
                }
            }
        }
    }

    if(state.showEditor){
        EditNoteDialog(
            title = state.title,
            body = state.body,
            isEditing = state.editing != null,
            onTitleChange = vm::onTitleChange,
            onBodyChange = vm::onBodyChange,
            onDismiss = vm::closeEditor,
            onSave = vm::save
        )
    }
}


@Composable
private fun NoteRow(note: NoteEntity, onClick : () -> Unit, onDelete: () -> Unit){
    ElevatedCard(onClick = onClick){
        Row(
            Modifier.fillMaxWidth().padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ){
            Column(Modifier.weight(1f)){
                Text(
                    if(note.title.isBlank()) "(Untitled)" else note.title,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    note.body,
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
            IconButton(onClick = onDelete){
                Icon(Icons.Filled.Delete, contentDescription = "Delete")
            }
        }
    }
}

