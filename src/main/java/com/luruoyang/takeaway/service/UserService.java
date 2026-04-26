package com.luruoyang.takeaway.service;

import com.luruoyang.takeaway.domain.dto.UserListDto;
import com.luruoyang.takeaway.domain.entity.User;

import java.util.Collection;
import java.util.List;

public interface UserService {
    User findById(Long id);

    List<User> findListByIds(Collection<Long> ids);

    Boolean removeById(Long id);

    Boolean removeListByIds(Collection<Long> ids);

    Boolean save(User user);

    Boolean saveBatch(UserListDto dto);

    Boolean update(User user);

    Boolean updateBatch(UserListDto dto);
}
