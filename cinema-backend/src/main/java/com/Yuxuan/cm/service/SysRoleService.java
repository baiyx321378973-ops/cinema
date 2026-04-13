package com.Yuxuan.cm.service;

import com.Yuxuan.cm.domain.SysRole;

import java.util.List;

/**
 * 系统角色服务层
 *
 * @author: Yuxuan
 * @Date: 2026-2-4
 */
public interface SysRoleService {

    List<SysRole> findAllRoles();

    SysRole findRoleById(Long id);

    int addRole(SysRole sysRole);

    int updateRole(SysRole sysRole);

    int deleteRole(Long[] ids);

    int allotRight(Long roleId, Long[] resourceIds);
}
