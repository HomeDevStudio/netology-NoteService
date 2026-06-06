package ru.netology

data class NoteComment(
    val id: Int = 0,
    val noteId: Int,
    var message: String
)
