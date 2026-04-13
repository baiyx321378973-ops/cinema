package com.Yuxuan.cm.service.impl;

import com.Yuxuan.cm.domain.SysSession;
import com.Yuxuan.cm.domain.vo.SysSessionVo;
import com.Yuxuan.cm.mapper.SysSessionMapper;
import com.Yuxuan.cm.service.SysSessionService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * 电影场次服务层实现类
 *
 * @author: Yuxuan
 * @Date: 2026-2-4
 */
@Service
public class SysSessionServiceImpl implements SysSessionService {

    @Resource
    private SysSessionMapper sysSessionMapper;

    @Override
    public List<SysSession> findByVo(SysSessionVo sysSessionVo) {
        return sysSessionMapper.findByVo(sysSessionVo);
    }

    @Override
    public List<SysSession> findSessionByMovieIdOrHallId(SysSession sysSession) {
        return sysSessionMapper.findSessionByMovieIdOrHallId(sysSession);
    }

    @Override
    public SysSession findSessionById(Long id) {
        return sysSessionMapper.findSessionById(id);
    }

    @Override
    public SysSession findOneSession(Long id) {
        return sysSessionMapper.findOneSession(id);
    }

    @Override
    public int addSession(SysSession sysSession) {
        return sysSessionMapper.addSession(sysSession);
    }

    @Override
    public int updateSession(SysSession sysSession) {
        // 验证已售座位数不大于总座位数
        if (sysSession.getSeatNums() != null && sysSession.getSallNums() != null) {
            if (sysSession.getSallNums() > sysSession.getSeatNums()) {
                throw new IllegalArgumentException("已售座位数不能大于总座位数");
            }
        }
        return sysSessionMapper.updateSession(sysSession);
    }

    @Override
    public int deleteSession(Long[] ids) {
        int rows = 0;
        for (Long id : ids) {
            rows += sysSessionMapper.deleteSession(id);
        }
        return rows;
    }

    @Override
    public List<SysSession> findSessionByMovieId(Long movieId) {
        return sysSessionMapper.findSessionByMovieId(movieId);
    }
}
