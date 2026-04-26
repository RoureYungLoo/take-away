package com.luruoyang.takeaway.service;

import com.luruoyang.takeaway.domain.entity.User;

public interface UserService {
    User findById(Long id);
}
