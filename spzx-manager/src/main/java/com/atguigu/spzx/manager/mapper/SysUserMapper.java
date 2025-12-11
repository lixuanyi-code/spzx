package com.atguigu.spzx.manager.mapper;


import com.atguigu.spzx.model.dto.system.SysUserDto;
import com.atguigu.spzx.model.entity.system.SysUser;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface SysUserMapper {
    // 根据用户名查询用户信息
    SysUser selectUserINfoByUsername(String username);
    // 分页查询用户信息
    List<SysUser> findByPage(SysUserDto sysUserDto);
    // 添加用户
    void save(SysUser sysUser);
    // 修改用户
    void update(SysUser sysUser);
    // 删除用户
    void deleteById(Long userId);
}
