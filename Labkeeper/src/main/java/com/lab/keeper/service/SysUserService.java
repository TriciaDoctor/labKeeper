package com.lab.keeper.service;

import com.lab.keeper.dto.LoginDTO;
import com.lab.keeper.dto.UserDTO;
import com.lab.keeper.common.result.PageResult;
import com.lab.keeper.vo.LoginVO;
import com.lab.keeper.vo.UserVO;

public interface SysUserService {

    LoginVO login(LoginDTO dto);

    PageResult<UserVO> listUsers(String username, String realName, String role, Integer status, int page, int size);

    UserVO getUserById(Long id);

    void addUser(UserDTO dto);

    void updateUser(UserDTO dto);

    void updateStatus(Long id, Integer status);

    void deleteUser(Long id);

    void changePassword(Long id, String oldPassword, String newPassword);
}
