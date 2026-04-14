package com.usermanage.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserListItem {
    private Long id;
    private String username;
    private String phone;
    private Integer status;
    private LocalDateTime createTime;
}
