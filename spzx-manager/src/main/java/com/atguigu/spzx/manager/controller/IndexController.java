package com.atguigu.spzx.manager.controller;

import com.atguigu.spzx.manager.service.SysMenuService;
import com.atguigu.spzx.manager.service.SysUserService;
import com.atguigu.spzx.manager.service.ValidateCodeService;
import com.atguigu.spzx.model.dto.system.LoginDto;
import com.atguigu.spzx.model.entity.system.SysUser;
import com.atguigu.spzx.model.vo.common.Result;
import com.atguigu.spzx.model.vo.common.ResultCodeEnum;
import com.atguigu.spzx.model.vo.system.LoginVo;
import com.atguigu.spzx.model.vo.system.SysMenuVo;
import com.atguigu.spzx.model.vo.system.ValidateCodeVo;
import com.atguigu.spzx.utils.AuthContextUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "用户接口")
@RestController
@RequestMapping(value = "/admin/system/index")
public class IndexController {

    @Autowired
    private SysUserService sysUserService;

    @Autowired
    private ValidateCodeService validateCodeService;

    @Autowired
    private SysMenuService sysMenuService;

    //查询用户可以操作的菜单
    @GetMapping("/menus")
    public Result menus(){
        List<SysMenuVo> list =  sysMenuService.findMenusByUserId();
        return Result.build(list, ResultCodeEnum.SUCCESS);
    }

    //用户退出
    @GetMapping("/logout")
    public Result logout(@RequestHeader(name = "token") String  token) {
         sysUserService.logout(token);
        return Result.build(null, ResultCodeEnum.SUCCESS);
    }


    //获取当前用户登录信息
    @GetMapping("/getUserInfo")
    public Result getUserInfo(@RequestHeader(name = "token") String  token) {
        //返回用户信息
        return Result.build(AuthContextUtil.get()  , ResultCodeEnum.SUCCESS) ;
    }

    //生成图片的验证码
    @GetMapping("/generateValidateCode")
    public Result<ValidateCodeVo> generateValidateCode() {
        ValidateCodeVo validateCodeVo = validateCodeService.generateValidateCode();
        return Result.build(validateCodeVo, ResultCodeEnum.SUCCESS);
    }
    //用户登录
    @PostMapping("login")
    @Operation(summary = "登录接口")
    public Result login (@RequestBody LoginDto loginDto){
      LoginVo loginVo = sysUserService.login(loginDto);
      return Result.build(loginVo, ResultCodeEnum.SUCCESS);
    }



}
