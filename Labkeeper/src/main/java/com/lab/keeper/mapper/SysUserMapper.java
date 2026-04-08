package com.lab.keeper.mapper;

import com.lab.keeper.entity.SysUser;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface SysUserMapper {

    SysUser selectByUsername(@Param("username") String username);

    SysUser selectById(@Param("id") Long id);

    List<SysUser> selectList(@Param("username") String username,
                             @Param("realName") String realName,
                             @Param("role") String role,
                             @Param("status") Integer status);

    int insert(SysUser user);

    int update(SysUser user);

    int updateStatus(@Param("id") Long id, @Param("status") Integer status);

    int deleteById(@Param("id") Long id);
}
