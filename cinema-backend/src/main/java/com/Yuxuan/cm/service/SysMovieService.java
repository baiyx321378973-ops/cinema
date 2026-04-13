package com.Yuxuan.cm.service;

import com.Yuxuan.cm.domain.SysMovie;
import com.Yuxuan.cm.domain.vo.SysMovieVo;

import java.util.List;

/**
 * 电影服务层
 *
 * @author: Yuxuan
 * @Date: 2026-2-4
 */
public interface SysMovieService {

    List<SysMovie> findAllMovies(SysMovieVo sysMovieVo);

    SysMovie findMovieById(Long id);

    SysMovie findOneMovie(Long id);

    int addMovie(SysMovie sysMovie);

    int updateMovie(SysMovie sysMovie);

    int deleteMovie(Long[] ids);

    List<SysMovie> totalBoxOfficeList();

    List<SysMovie> domesticBoxOfficeList();

    List<SysMovie> foreignBoxOfficeList();

}
