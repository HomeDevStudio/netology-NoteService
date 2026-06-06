package ru.netology

import ru.netology.exceptions.NoteNotFoundException
import ru.netology.exceptions.StringIsEmptyException

object NoteService : CrudService<Note> {

    private var notes = mutableListOf<Note>()
    private var noteId = 0

    override fun create(entity: Note): Int {
        notes.add(entity.copy(id = ++noteId))
        return notes.last().id
    }

    override fun getById(id: Int): Note {
        var res: Note? = null

        for (note in notes) {
            if (note.id == id) {
                res = note
            }
        }
        return res ?: throw NoteNotFoundException("note not found with id $noteId")
    }

    override fun getAll(): MutableList<Note> {
        return notes
    }

    override fun update(entity: Note): Int {
        val note = getById(entity.id)
        if (entity.title.isEmpty()) throw StringIsEmptyException("title is empty")
        if (entity.text.isEmpty()) throw StringIsEmptyException("text is empty")
        note.title = entity.title
        note.text = entity.text
        return 1
    }

    override fun delete(id: Int): Int {
        notes.remove(getById(id))
        return 1
    }

    fun clear() {
        notes.clear()
        noteId = 0
    }

    fun size(): Int {
        return notes.size
    }
}