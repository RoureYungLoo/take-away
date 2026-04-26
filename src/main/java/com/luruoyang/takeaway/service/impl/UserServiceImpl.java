package com.luruoyang.takeaway.service.impl;

import com.luruoyang.takeaway.domain.dto.UserListDto;
import com.luruoyang.takeaway.domain.entity.User;
import com.luruoyang.takeaway.mapper.UserMapper;
import com.luruoyang.takeaway.service.UserService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    @Resource
    private UserMapper userMapper;

    @Override
    public User findById(Long id) {
        User user = userMapper.selectById(id);
        return user;
    }

    @Override
    public List<User> findListByIds(Collection<Long> ids) {
        return userMapper.selectByIds(ids);
    }

    @Override
    public Boolean removeById(Long id) {
        return userMapper.deleteById(id) > 0;
    }

    @Override
    public Boolean removeListByIds(Collection<Long> ids) {
        return userMapper.deleteByIds(ids) > 0;
    }

    @Override
    public Boolean save(User user) {
        return userMapper.insert(user) != null;
    }

    @Override
    public Boolean saveBatch(UserListDto dto) {
        return null;
    }

    @Override
    public Boolean update(User user) {
        return null;
    }

    @Override
    public Boolean updateBatch(UserListDto dto) {
        return null;
    }
}
