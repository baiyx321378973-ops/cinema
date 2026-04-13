package com.Yuxuan.cm.domain.vo;

import lombok.Data;

import java.io.Serializable;

/**
 * 封装用户登录输入的信息
 *
 * @author: Yuxuan
 * @Date: 2026-2-4
 */
@Data
public class SysUserVo implements Serializable {

    private String userName;

    private String password;
}
