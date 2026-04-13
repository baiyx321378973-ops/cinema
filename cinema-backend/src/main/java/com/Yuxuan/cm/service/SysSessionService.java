package com.Yuxuan.cm.service;

import com.Yuxuan.cm.domain.SysSession;
import com.Yuxuan.cm.domain.vo.SysSessionVo;

import java.util.List;

/**
 * 电影场次服务层
 *
 * @author: Yuxuan
 * @Date: 2026-2-4
 */
public interface SysSessionService {

    List<SysSession> findByVo(SysSessionVo sysSessionVo);

    List<SysSession> findSessionByMovieIdOrHallId(SysSession sysSession);

    SysSession findSessionById(Long id);

    SysSession findOneSession(Long id);

    int addSession(SysSession sysSession);

    int updateSession(SysSession sysSession);

    int deleteSession(Long[] id);

    List<SysSession> findSessionByMovieId(Long movieId);

}
