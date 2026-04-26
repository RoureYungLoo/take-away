package com.luruoyang.takeaway.mapper;

import com.luruoyang.takeaway.domain.entity.User;

public interface UserMapper {

    User selectById(Long id);
}
