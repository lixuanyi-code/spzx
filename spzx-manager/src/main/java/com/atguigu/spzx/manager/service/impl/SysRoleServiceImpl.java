package com.atguigu.spzx.manager.service.impl;

import com.atguigu.spzx.manager.mapper.SysRoleMapper;
import com.atguigu.spzx.manager.mapper.SysRoleUserMapper;
import com.atguigu.spzx.manager.service.SysRoleService;
import com.atguigu.spzx.model.dto.system.SysRoleDto;
import com.atguigu.spzx.model.entity.system.SysRole;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class SysRoleServiceImpl implements SysRoleService {

    @Autowired
    private SysRoleMapper sysRoleMapper;
    @Autowired
    private SysRoleUserMapper sysRoleUserMapper;
    @Override
    public PageInfo<SysRole> findByPage(SysRoleDto sysRoleDto, Integer current, Integer limit) {

        //设置分页参数
        PageHelper.startPage(current,limit);
        //查询数据
        List<SysRole> list = sysRoleMapper.findByPage(sysRoleDto);
        //封装成pageInfo
        PageInfo<SysRole> pageInfo = new PageInfo<>(list);

        return pageInfo;
    }

    @Override
    public void saveSysRole(SysRole sysRole) {
        sysRoleMapper.save(sysRole);
    }

    @Override
    public void updateSysRole(SysRole sysRole) {
        sysRoleMapper.update(sysRole);
    }

    @Override
    public void deleteById(Long roleId) {
        sysRoleMapper.deleteById(roleId);
    }

    @Override
    public Map<String, Object> findAll(Long userId) {
        //1.查询所有的角色
        List<SysRole> sysRoleList = sysRoleMapper.findAll();

        // 2.当前用户分配过的角色列表
        //根据userId查询用户已经分配过的角色
        List<Long> roleIds= sysRoleUserMapper.selectRoleIdsByUserId(userId);

        Map<String,Object> map = new HashMap<>();
        map.put("allRolesList",sysRoleList);
        map.put("sysUserRoles",roleIds);

        return map;
    }
}
