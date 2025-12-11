package com.atguigu.spzx.manager.service;

import com.atguigu.spzx.model.dto.system.AssginRoleDto;
import com.atguigu.spzx.model.dto.system.LoginDto;
import com.atguigu.spzx.model.dto.system.SysUserDto;
import com.atguigu.spzx.model.entity.system.SysUser;
import com.atguigu.spzx.model.vo.system.LoginVo;
import com.github.pagehelper.PageInfo;

public interface SysUserService {
    // 用户登录
    LoginVo login(LoginDto loginDto);
    // 获取用户信息
    SysUser getUserInfo(String token);
    // 登出 用户登出
    void logout(String token);
    //用户条件分页查询接口
    PageInfo<SysUser> findByPage(Integer pageNum, Integer pageSize, SysUserDto sysUserDto);
    // 添加用户
    void saveSysUser(SysUser sysUser);
    // 修改用户
    void updateSysUser(SysUser sysUser);
    // 删除用户
    void deleteById(Long userId);
    // 分配角色
    void doAssign(AssginRoleDto assginRoleDto);
}
