package com.usermanage.dto;

import lombok.Data;

@Data
public class UserProfile {
    private Long id;
    private String username;
    private String phone;
    private Integer status;
}
