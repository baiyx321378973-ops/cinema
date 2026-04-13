package com.Yuxuan.cm.domain.vo;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

/**
 * 封装电影查询的条件
 *
 * @author: Yuxuan
 * @Date: 2026-2-4
 */
@Data
public class SysMovieVo implements Serializable {

    private String movieName;

    private String movieArea;

    private Long movieCategoryId;

    private Date startDate;

    private Date endDate;

    private String orderByColumn;

    private String isAsc;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SysMovieVo that = (SysMovieVo) o;
        return Objects.equals(movieName, that.movieName) && Objects.equals(movieArea, that.movieArea) && Objects.equals(movieCategoryId, that.movieCategoryId) && Objects.equals(startDate, that.startDate) && Objects.equals(endDate, that.endDate) && Objects.equals(orderByColumn, that.orderByColumn) && Objects.equals(isAsc, that.isAsc);
    }

    @Override
    public int hashCode() {
        return Objects.hash(movieName, movieArea, movieCategoryId, startDate, endDate, orderByColumn, isAsc);
    }

}
