package ru.netology

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Before
import org.junit.Test
import ru.netology.exceptions.CommentNotFoundException
import ru.netology.exceptions.NoteNotFoundException
import ru.netology.exceptions.StringIsEmptyException

class NoteCommentServiceTest {
    val service = NoteCommentService
    val noteService = NoteService

    @Before
    fun before() {
        service.clear()
        noteService.clear()
        noteService.create(Note(title = "title1", text = "text1"))
    }

    @Test
    fun create() {
        val id = service.create(NoteComment(noteId = 1, message = "message1"))
        assertEquals(1, id)
        val size = service.size()
        assertEquals(1, size)
    }

    @Test
    fun getById() {
        service.create(NoteComment(noteId = 1, message = "message1"))
        service.create(NoteComment(noteId = 1, message = "message2"))
        val comment = service.getById(2)
        assertEquals(2, comment.id)
    }

    @Test(expected = CommentNotFoundException::class)
    fun getByIdWithException() {
        service.getById(2)
    }

    @Test
    fun getAll() {
        service.create(NoteComment(noteId = 1, message = "message1"))
        service.create(NoteComment(noteId = 1, message = "message2"))
        val size = service.getAll().size
        assertEquals(2, size)
    }

    @Test
    fun update() {
        service.create(NoteComment(noteId = 1, message = "message1"))
        service.create(NoteComment(noteId = 1, message = "message2"))
        val code = service.update(NoteComment(2, noteId = 1, message = "message2_update"))
        assertEquals(1, code)
        val comment = service.getById(2)
        assertEquals("message2_update", comment.message)
    }

    @Test(expected = NoteNotFoundException::class)
    fun updateWithNoteNotFoundException() {
        service.update(NoteComment(1, 2, "message2_update"))
    }

    @Test(expected = CommentNotFoundException::class)
    fun updateWithCommentNotFoundException() {
        service.update(NoteComment(1, 1, "message2_update"))
    }

    @Test(expected = StringIsEmptyException::class)
    fun updateWithMessageStringIsEmptyException() {
        service.create(NoteComment(noteId = 1, message = "message1"))
        service.update(NoteComment(1, 1, ""))
    }

    @Test
    fun delete() {
        service.create(NoteComment(noteId = 1, message = "message1"))
        service.create(NoteComment(noteId = 1, message = "message2"))
        val code = service.delete(1)
        assertEquals(1, code)
    }

    @Test(expected = CommentNotFoundException::class)
    fun deleteWithException() {
        service.delete(1)
    }

    @Test
    fun restore() {
        service.create(NoteComment(noteId = 1, message = "message1"))
        service.create(NoteComment(noteId = 1, message = "message2"))
        service.delete(1)
        val code = service.restore(1)
        assertEquals(1, code)
        val comment = service.getById(1)
        assertNotNull(comment)
        assertEquals("message1", comment.message)
    }
}