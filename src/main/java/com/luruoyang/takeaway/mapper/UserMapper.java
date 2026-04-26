package com.luruoyang.takeaway.mapper;

import com.luruoyang.takeaway.domain.entity.User;

import java.util.Collection;
import java.util.List;

public interface UserMapper {

    User selectById(Long id);

    List<User> selectByIds(Collection<Long> ids);

    int deleteById(Long id);

    int deleteByIds(Collection<Long> ids);

    User insert(User user);
}
