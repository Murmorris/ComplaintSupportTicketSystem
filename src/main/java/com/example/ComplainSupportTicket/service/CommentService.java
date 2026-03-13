package com.example.ComplainSupportTicket.service;

import com.example.ComplainSupportTicket.model.Comment;
import java.util.List;
import java.util.Optional;

public interface CommentService {
    Comment createComment(Comment comment);

    List<Comment> getCommentsByTicket(Long ticketId);

    Optional<Comment> getCommentById(Long id);

    void deleteComment(Long id);
}
