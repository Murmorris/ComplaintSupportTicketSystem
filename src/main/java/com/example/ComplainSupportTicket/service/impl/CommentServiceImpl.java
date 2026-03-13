package com.example.ComplainSupportTicket.service.impl;

import com.example.ComplainSupportTicket.model.Comment;
import com.example.ComplainSupportTicket.repository.CommentRepository;
import com.example.ComplainSupportTicket.service.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService {
    private final CommentRepository commentRepository;

    @Override
    public Comment createComment(Comment comment) {
        return commentRepository.save(comment);
    }

    @Override
    public List<Comment> getCommentsByTicket(Long ticketId) {
        return commentRepository.findByTicketTicketId(ticketId);
    }

    @Override
    public Optional<Comment> getCommentById(Long id) {
        return commentRepository.findById(id);
    }

    @Override
    public void deleteComment(Long id) {
        commentRepository.deleteById(id);
    }
}
