package org.tugas3.project.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import org.tugas3.project.data.Note

class NotesViewModel : ViewModel() {
    private val _notes = MutableStateFlow<List<Note>>(
        listOf(
            Note(1, "Belajar Jetpack Compose", "Mempelajari dasar-dasar navigasi di Compose.", "20 Okt 2023", category = "Education"),
            Note(2, "Tugas PAM", "Mengerjakan tugas praktikum minggu 5.", "21 Okt 2023", isFavorite = true, category = "Work"),
            Note(3, "Belanja Bulanan", "Membeli keperluan dapur dan sabun.", "22 Okt 2023", category = "Personal")
        )
    )
    val notes: StateFlow<List<Note>> = _notes.asStateFlow()

    fun addNote(title: String, content: String, category: String = "General") {
        _notes.update { currentNotes ->
            val newId = (currentNotes.maxOfOrNull { it.id } ?: 0) + 1
            val date = "Today" // Simplified for now
            currentNotes + Note(newId, title, content, date, category = category)
        }
    }

    fun updateNote(id: Int, title: String, content: String, category: String = "General") {
        _notes.update { currentNotes ->
            currentNotes.map {
                if (it.id == id) it.copy(title = title, content = content, category = category) else it
            }
        }
    }

    fun toggleFavorite(id: Int) {
        _notes.update { currentNotes ->
            currentNotes.map {
                if (it.id == id) it.copy(isFavorite = !it.isFavorite) else it
            }
        }
    }

    fun deleteNote(id: Int) {
        _notes.update { currentNotes ->
            currentNotes.filterNot { it.id == id }
        }
    }
}
