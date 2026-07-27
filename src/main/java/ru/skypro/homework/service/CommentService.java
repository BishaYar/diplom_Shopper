package ru.skypro.homework.service;

import ru.skypro.homework.dto.Comment;
import ru.skypro.homework.dto.CommentCreateUpdate;
import ru.skypro.homework.dto.Comments;

public interface CommentService {
    Comments getComments(Integer adId);

    Comment addComment(Integer adId, CommentCreateUpdate commentDto, String authorEmail);

    void deleteComment(Integer adId, Integer commentId, String authorEmail);

    Comment updateComment(Integer adId, Integer commentId, CommentCreateUpdate commentDto, String authorEmail);

    boolean isCommentOwner(Integer commentId, String email);
}
