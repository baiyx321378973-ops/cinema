package com.Yuxuan.cm.domain.vo;

import com.Yuxuan.cm.domain.SysBill;
import lombok.Data;

import java.io.Serializable;

/**
 * 接收前端增加订单的数据
 *
 * @author: Yuxuan
 * @Date: 2026-2-4
 */
@Data
public class SysBillVo implements Serializable {

    //订单信息
    private SysBill sysBill;

    //若成功更新后场次的座位信息
    private String sessionSeats;

}
