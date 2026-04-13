package com.Yuxuan.cm.service;

import com.Yuxuan.cm.domain.SysResource;

import java.util.List;

/**
 * 系统资源服务层
 *
 * @author: Yuxuan
 * @Date: 2026-2-4
 */
public interface SysResourceService {

    List<SysResource> findAllResources();

    List<SysResource> findWithChildren();

    List<SysResource> findAllWithAllChildren();

    SysResource findResourceById(Long id);

    int addResource(SysResource sysResource);

    int updateResource(SysResource sysResource);

    int deleteResource(Long[] ids);
}
