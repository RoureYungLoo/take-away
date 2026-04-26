package com.luruoyang.takeaway.domain.entity;

import lombok.Data;

@Data

public class User {
    private Long id;
    private String name;
    private String phone;
    private String sex;
    private String id_number;
    private String avatar;
    private Integer status;
}
