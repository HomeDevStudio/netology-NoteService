package ru.netology

import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import ru.netology.exceptions.NoteNotFoundException
import ru.netology.exceptions.StringIsEmptyException

class NoteServiceTest {
    val service = NoteService

    @Before
    fun setUp() {
        service.clear()
    }

    @Test
    fun create() {
        val id = service.create(Note(title = "title1", text = "text1"))
        assertEquals(1, id)
        val size = service.size()
        assertEquals(1, size)
    }

    @Test
    fun getById() {
        service.create(Note(title = "title1", text = "text1"))
        service.create(Note(title = "title2", text = "text2"))
        val note = service.getById(2)
        assertEquals(2, note.id)
    }

    @Test(expected = NoteNotFoundException::class)
    fun getByIdWithException() {
        service.getById(2)
    }

    @Test
    fun getAll() {
        service.create(Note(title = "title1", text = "text1"))
        service.create(Note(title = "title2", text = "text2"))
        val size = service.getAll().size
        assertEquals(2, size)
    }

    @Test
    fun update() {
        service.create(Note(title = "title1", text = "text1"))
        service.create(Note(title = "title2", text = "text2"))
        val code = service.update(Note(2, "title2_update", "text2_update"))
        assertEquals(1, code)
        val note = service.getById(2)
        assertEquals("title2_update", note.title)
        assertEquals("text2_update", note.text)
    }

    @Test(expected = NoteNotFoundException::class)
    fun updateWithNoteNotFoundException() {
        service.update(Note(2, "title2_update", "text2_update"))
    }

    @Test(expected = StringIsEmptyException::class)
    fun updateWithTitleStringIsEmptyException() {
        service.create(Note(title = "title1", text = "text1"))
        service.update(Note(1, "", "text1_update"))
    }

    @Test(expected = StringIsEmptyException::class)
    fun updateWithTextStringIsEmptyException() {
        service.create(Note(title = "title1", text = "text1"))
        service.update(Note(1, "title1_update", ""))
    }

    @Test
    fun delete() {
        service.create(Note(title = "title1", text = "text1"))
        service.create(Note(title = "title2", text = "text2"))
        val code = service.delete(1)
        assertEquals(1, code)
    }

    @Test(expected = NoteNotFoundException::class)
    fun deleteWithException() {
        service.delete(1)
    }
}