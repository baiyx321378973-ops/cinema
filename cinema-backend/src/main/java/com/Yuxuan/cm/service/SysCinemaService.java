package com.Yuxuan.cm.service;

import com.Yuxuan.cm.domain.SysCinema;


/**
 * 电影院服务层接口
 *
 * @author: Yuxuan
 * @Date: 2026-2-4
 */
public interface SysCinemaService {

    SysCinema findCinema();

    int updateCinema(SysCinema sysCinema);

    SysCinema findCinemaById(Long id);

}
