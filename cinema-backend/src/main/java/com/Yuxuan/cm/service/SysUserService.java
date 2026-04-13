package com.Yuxuan.cm.service;

import com.Yuxuan.cm.domain.LoginUser;
import com.Yuxuan.cm.domain.SysUser;
import com.Yuxuan.cm.domain.vo.SysUserVo;

import java.util.List;

/**
 * 用户相关 服务层
 *
 * @author: Yuxuan
 * @Date: 2026-2-4
 */
public interface SysUserService {

    List<SysUser> findAllUsers(SysUser sysUser);

    SysUser findUserById(Long id);

    SysUser findUserByName(String userName);

    int addUser(SysUser sysUser);

    int updateUser(SysUser sysUser);

    int deleteUser(Long[] ids);

    LoginUser login(SysUserVo sysUserVo);

    LoginUser findLoginUser(SysUserVo sysUserVo);

    boolean isUserNameUnique(String userName, Long userId);
}
