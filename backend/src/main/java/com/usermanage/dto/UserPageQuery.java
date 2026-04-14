package com.usermanage.dto;

import lombok.Data;

@Data
public class UserPageQuery {
    private String username;
    private String phone;
    /** 0 / 1，不传则查全部 */
    private Integer status;
    private long current = 1;
    private long size = 10;
}
