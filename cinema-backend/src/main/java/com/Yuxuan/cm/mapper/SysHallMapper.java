package com.Yuxuan.cm.mapper;

import com.Yuxuan.cm.domain.SysHall;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 排座持久层
 *
 * @author: Yuxuan
 * @Date: 2026-2-4
 */
@Mapper
public interface SysHallMapper {

    List<SysHall> findAllHalls(SysHall sysHall);

    SysHall findHallById(SysHall sysHall);

    int addHall(SysHall sysHall);

    int updateHall(SysHall sysHall);

    int deleteHall(SysHall sysHall);
}
