package com.example.ComplainSupportTicket.service.impl;

import com.example.ComplainSupportTicket.model.UserDetail;
import com.example.ComplainSupportTicket.repository.UserDetailRepository;
import com.example.ComplainSupportTicket.service.UserDetailService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserDetailServiceImpl implements UserDetailService {
    private final UserDetailRepository userDetailRepository;

    @Override
    public UserDetail saveUserDetail(UserDetail userDetail) {
        return userDetailRepository.save(userDetail);
    }

    @Override
    public Optional<UserDetail> getUserDetailById(Long id) {
        return userDetailRepository.findById(id);
    }
}
