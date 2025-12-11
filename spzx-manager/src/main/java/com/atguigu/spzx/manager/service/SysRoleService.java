package com.atguigu.spzx.manager.service;

import com.atguigu.spzx.model.dto.system.SysRoleDto;
import com.atguigu.spzx.model.entity.system.SysRole;
import com.github.pagehelper.PageInfo;

import java.util.Map;

public interface SysRoleService {
    // 分页查询
    PageInfo<SysRole> findByPage(SysRoleDto sysRoleDto, Integer current, Integer limit);
    //  添加角色
    void saveSysRole(SysRole sysRole);
    // 修改角色
    void updateSysRole(SysRole sysRole);

    void deleteById(Long roleId);
    // 查询所有角色
    Map<String, Object> findAll(Long userId);
}
