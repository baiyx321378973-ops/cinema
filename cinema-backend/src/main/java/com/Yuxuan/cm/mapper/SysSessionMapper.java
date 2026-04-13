package com.Yuxuan.cm.mapper;

import com.Yuxuan.cm.domain.SysSession;
import com.Yuxuan.cm.domain.vo.SysSessionVo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 电影场次持久层
 *
 * @author: Yuxuan
 * @Date: 2026-2-4
 */
@Mapper
public interface SysSessionMapper {

    List<SysSession> findByVo(SysSessionVo sysSessionVo);

    List<SysSession> findSessionByMovieIdOrHallId(SysSession sysSession);

    SysSession findSessionById(Long id);

    SysSession findOneSession(Long id);

    int addSession(SysSession sysSession);

    int updateSession(SysSession sysSession);

    int deleteSession(Long id);

    List<SysSession> findSessionByMovieId(Long movieId);

}
