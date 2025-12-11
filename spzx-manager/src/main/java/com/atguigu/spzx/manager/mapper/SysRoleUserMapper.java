package com.atguigu.spzx.manager.mapper;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface SysRoleUserMapper {
    // 删除用户角色关系
    void deleteByUserId(Long userId);
    // 保存用户角色关系
    void doAssign(Long userId, Long roleId);
    // 查询用户角色关系
    List<Long> selectRoleIdsByUserId(Long userId);
}
