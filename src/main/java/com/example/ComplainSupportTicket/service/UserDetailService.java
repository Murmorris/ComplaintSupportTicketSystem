package com.example.ComplainSupportTicket.service;

import com.example.ComplainSupportTicket.model.UserDetail;
import java.util.Optional;

public interface UserDetailService {
    UserDetail saveUserDetail(UserDetail userDetail);

    Optional<UserDetail> getUserDetailById(Long id);
}
