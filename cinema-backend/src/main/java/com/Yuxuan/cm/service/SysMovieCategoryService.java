package com.Yuxuan.cm.service;

import com.Yuxuan.cm.domain.SysMovieCategory;
import com.Yuxuan.cm.domain.SysMovieToCategory;

import java.util.List;

/**
 * 电影分类服务层
 *
 * @author: Yuxuan
 * @Date: 2026-2-4
 */
public interface SysMovieCategoryService {

    List<SysMovieCategory> findAllCategorys();

    SysMovieCategory findCategoryById(Long id);

    int addCategory(SysMovieCategory sysMovieCategory);

    int updateCategory(SysMovieCategory sysMovieCategory);

    int deleteCategory(Long[] ids);

    int addMovieToCategory(SysMovieToCategory sysMovieToCategory);

    int deleteMovieToCategory(SysMovieToCategory sysMovieToCategory);


}
