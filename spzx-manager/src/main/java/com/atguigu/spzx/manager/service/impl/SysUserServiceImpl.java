package com.atguigu.spzx.manager.service.impl;

import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.atguigu.spzx.common.exception.GuiguException;
import com.atguigu.spzx.manager.constant.RedisConstant;
import com.atguigu.spzx.manager.mapper.SysRoleUserMapper;
import com.atguigu.spzx.manager.mapper.SysUserMapper;
import com.atguigu.spzx.manager.service.SysUserService;
import com.atguigu.spzx.model.dto.system.AssginRoleDto;
import com.atguigu.spzx.model.dto.system.LoginDto;
import com.atguigu.spzx.model.dto.system.SysUserDto;
import com.atguigu.spzx.model.entity.system.SysUser;
import com.atguigu.spzx.model.vo.common.ResultCodeEnum;
import com.atguigu.spzx.model.vo.system.LoginVo;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.github.pagehelper.util.StringUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Service
public class SysUserServiceImpl implements SysUserService {

    @Autowired
    private SysUserMapper sysUserMapper;
    @Autowired
    private RedisTemplate<String,String> redisTemplate;
    @Autowired
    private SysRoleUserMapper sysRoleUserMapper;

    @Override
    public LoginVo login(LoginDto loginDto) {

        //获取输入验证码和存储到redis中的key
        String captcha = loginDto.getCaptcha();
        String key = loginDto.getCodeKey();
        //获取redis中的验证码
        String redisCode= redisTemplate.opsForValue().get("user:validate" + key);
        //验证码校验
        if(StrUtil.isEmpty(redisCode) || !StrUtil.equalsIgnoreCase(redisCode,captcha)){
            //如果不一致，提示用户校验失败
            throw new GuiguException(ResultCodeEnum.VALIDATECODE_ERROR);
        }

        //如果一致，删除redis中的验证码
        redisTemplate.delete("user:validate" + key);

        //1.获取提交用户名,loginDto获取
        String username = loginDto.getUserName();
        //2.根据用户名查询用户信息表sys_user
        SysUser sysUser = sysUserMapper.selectUserINfoByUsername(username);
        //3.判断用户是否存在
        if(sysUser == null){
            throw new GuiguException(ResultCodeEnum.LOGIN_ERROR);
        }
        //4.如果查询用户名查询到用户信息， 用户存在
        //5.密码校验
        String database_password = sysUser.getPassword();
        String input_password = loginDto.getPassword();
        //把输入的密码进行md5加密
        input_password = DigestUtils.md5DigestAsHex(input_password.getBytes());
        if(!database_password.equals(input_password)){
            throw new GuiguException(ResultCodeEnum.LOGIN_ERROR);
        }
        //6.如果密码一致，登入成功，如果密码不一致，登入失败
        //7.登录成功，生成 token令牌
        String token = UUID.randomUUID().toString().replaceAll("-","");
        //8.把登录信息保存到redis中
        //key: token value: userInfo
        redisTemplate.opsForValue().set(RedisConstant.LOGIN_PREFIX + token,JSON.toJSONString(sysUser),7, TimeUnit.DAYS);
        //9.返回登录信息loginVO
        LoginVo loginVo = new LoginVo();
        loginVo.setToken(token);
        return loginVo;
    }

    @Override
    public SysUser getUserInfo(String token) {
        String userJson = redisTemplate.opsForValue().get(RedisConstant.LOGIN_PREFIX + token);
        //判断redis中是否存在该token对应的用户信息
        if(StrUtil.isEmpty(userJson)){
            throw new GuiguException(ResultCodeEnum.LOGIN_AUTH);
        }
        SysUser sysUser = JSON.parseObject(userJson, SysUser.class);
        return sysUser;
    }

    @Override
    public void logout(String token) {
        redisTemplate.delete(RedisConstant.LOGIN_PREFIX + token);
    }

    @Override
    public PageInfo<SysUser> findByPage(Integer pageNum, Integer pageSize, SysUserDto sysUserDto) {
        PageHelper.startPage(pageNum,pageSize);
        List<SysUser> list =  sysUserMapper.findByPage(sysUserDto);
        PageInfo<SysUser> pageInfo = new PageInfo<>(list);
        return pageInfo;
    }

    @Override
    public void saveSysUser(SysUser sysUser) {
        //1.判断用户名不能重复
        String username = sysUser.getUserName();
        SysUser dbsysUser = sysUserMapper.selectUserINfoByUsername(username);
        if(dbsysUser != null){
            throw new GuiguException(ResultCodeEnum.USER_NAME_IS_EXISTS );
        }
        //2.对输入的密码进行md5加密处理
        String password = sysUser.getPassword();
        password = DigestUtils.md5DigestAsHex(password.getBytes());
        sysUser.setPassword(password);

        //设置status的值
        sysUser.setStatus(1);
        //3.保存用户信息
        sysUserMapper.save(sysUser);
    }

    @Override
    public void updateSysUser(SysUser sysUser) {
        //1.判断用户名不能重复
        String username = sysUser.getUserName();
        SysUser dbsysUser = sysUserMapper.selectUserINfoByUsername(username);
        if(dbsysUser != null){
            throw new GuiguException(ResultCodeEnum.USER_NAME_IS_EXISTS );
        }

        sysUserMapper.update(sysUser);

    }

    @Override
    public void deleteById(Long userId) {
        sysUserMapper.deleteById(userId);
    }

    @Override
    public void doAssign(AssginRoleDto assginRoleDto) {
        // 1. 根据用户id删除用户之前分配过的角色数据
        sysRoleUserMapper.deleteByUserId(assginRoleDto.getUserId());
        //2.重新分配新的角色数据
        List<Long> roleIdList = assginRoleDto.getRoleIdList();
        //遍历得到每个角色id
        for(Long roleId : roleIdList){
            sysRoleUserMapper.doAssign(assginRoleDto.getUserId(),roleId);
        }
    }
}
