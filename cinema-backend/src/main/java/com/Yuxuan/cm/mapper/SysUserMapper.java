package com.Yuxuan.cm.mapper;

import com.Yuxuan.cm.domain.LoginUser;
import com.Yuxuan.cm.domain.SysUser;
import com.Yuxuan.cm.domain.vo.SysUserVo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 用户相关 持久层
 *
 * @author: Yuxuan
 * @Date: 2026-2-4
 */
@Mapper
public interface SysUserMapper {

    List<SysUser> findAllUsers(SysUser sysUser);

    SysUser findUserById(Long id);

    SysUser findUserByName(String userName);

    int addUser(SysUser sysUser);

    int updateUser(SysUser sysUser);

    int deleteUser(Long id);

    LoginUser findLoginUser(SysUserVo sysUserVo);

    List<Long> checkUserNameUnique(String userName);
}
