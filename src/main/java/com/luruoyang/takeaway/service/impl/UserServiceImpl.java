package com.luruoyang.takeaway.service.impl;

import com.luruoyang.takeaway.domain.entity.User;
import com.luruoyang.takeaway.mapper.UserMapper;
import com.luruoyang.takeaway.service.UserService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    @Resource
    private UserMapper userMapper;

    @Override
    public User findById(Long id) {
        User user = userMapper.selectById(id);
        return user;
    }
}
