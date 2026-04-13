package com.Yuxuan.cm.service.impl;

import com.Yuxuan.cm.domain.SysCinema;
import com.Yuxuan.cm.mapper.SysCinemaMapper;
import com.Yuxuan.cm.service.SysCinemaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 电影院服务层接口实现类
 *
 * @author: Yuxuan
 * @Date: 2026-2-4
 */
@Service
public class SysCinemaServiceImpl implements SysCinemaService {

    @Autowired
    private SysCinemaMapper sysCinemaMapper;

    @Override
    public SysCinema findCinema() {
        return sysCinemaMapper.findCinema();
    }

    @Override
    public int updateCinema(SysCinema sysCinema) {
        return sysCinemaMapper.updateCinema(sysCinema);
    }

    @Override
    public SysCinema findCinemaById(Long id) {
        return sysCinemaMapper.findCinemaById(id);
    }
}
