package ru.netology

import ru.netology.exceptions.CommentNotFoundException
import ru.netology.exceptions.StringIsEmptyException

object NoteCommentService : CrudService<NoteComment> {

    private var comments = mutableListOf<NoteComment>()
    private var commentId = 0
    private var deletedComments = mutableListOf<NoteComment>()

    override fun create(entity: NoteComment): Int {
        val note = NoteService.getById(entity.noteId) // проверка наличия заметки
        comments.add(entity.copy(id = ++commentId))
        return comments.last().id
    }

    override fun getById(id: Int): NoteComment {
        var res: NoteComment? = null

        for (comment in comments) {
            if (comment.id == id) {
                res = comment
            }
        }
        return res ?: throw CommentNotFoundException("comment not found with id $id")
    }

    override fun getAll(): MutableList<NoteComment> {
        return comments
    }

    override fun update(entity: NoteComment): Int {
        val note = NoteService.getById(entity.noteId) // проверка наличия заметки
        val comment = getById(entity.id)
        if (entity.message.isEmpty()) throw StringIsEmptyException("message is empty")
        comment.message = entity.message
        return 1
    }

    override fun delete(id: Int): Int {
        val comment = getById(id)
        comments.remove(comment)
        deletedComments.add(comment)
        return 1
    }

    fun getDeletedCommentById(id: Int): NoteComment {
        var res: NoteComment? = null

        for (comment in deletedComments) {
            if (comment.id == id) {
                res = comment
            }
        }
        return res ?: throw CommentNotFoundException("comment not found with id $id")
    }

    fun restore(id: Int): Int {
        val comment = getDeletedCommentById(id)
        deletedComments.remove(comment)
        comments.add(comment)
        return 1
    }

    fun clear() {
        comments.clear()
        commentId = 0
    }

    fun size(): Int {
        return comments.size
    }
}