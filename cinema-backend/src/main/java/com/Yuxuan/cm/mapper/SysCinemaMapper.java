package com.Yuxuan.cm.mapper;

import com.Yuxuan.cm.domain.SysCinema;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 影院持久层
 *
 * @author: Yuxuan
 * @Date: 2026-2-4
 */
@Mapper
public interface SysCinemaMapper {

    SysCinema findCinemaByCinemaId(@Param("cinema_id") Long cinema_id);

    SysCinema findCinema();

    int updateCinema(SysCinema sysCinema);

    SysCinema findCinemaById(Long id);

}
