package com.Yuxuan.cm.service;

import com.Yuxuan.cm.domain.SysHall;

import java.util.List;

/**
 * 观影排座服务层
 *
 * @author: Yuxuan
 * @Date: 2026-2-4
 */
public interface SysHallService {

    List<SysHall> findAllHalls(SysHall sysHall);

    SysHall findHallById(SysHall sysHall);

    int addHall(SysHall sysHall);

    int updateHall(SysHall sysHall);

    int deleteHall(SysHall[] sysHall);
}
