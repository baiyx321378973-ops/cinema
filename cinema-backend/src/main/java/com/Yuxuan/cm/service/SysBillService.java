package com.Yuxuan.cm.service;

import com.Yuxuan.cm.domain.SysBill;

import java.util.List;

/**
 * 订单服务层接口
 *
 * @author: Yuxuan
 * @Date: 2026-2-4
 */
public interface SysBillService {

    List<SysBill> findAllBills(SysBill sysBill);

    SysBill findBillById(Long id);

    Object addBill(SysBill sysBill);

    int updateBill(SysBill sysBill);

    int deleteBill(Long[] ids);

    List<SysBill> findTimeoutBill();

}
