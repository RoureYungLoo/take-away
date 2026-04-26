package com.luruoyang.takeaway.domain.dto;

import com.luruoyang.takeaway.domain.entity.User;
import lombok.Data;

import java.util.List;

@Data
public class UserListDto {
    private List<User> userList;
}
