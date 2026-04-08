package com.lab.keeper.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserDTO {

    private Long id;

    @NotBlank(message = "用户名不能为空")
    @Size(min = 3, max = 50, message = "用户名长度3-50位")
    private String username;

    @Size(min = 6, max = 50, message = "密码长度6-50位")
    private String password;

    private String realName;
    private String email;
    private String phone;
    private String role;
    private Integer status;
}
