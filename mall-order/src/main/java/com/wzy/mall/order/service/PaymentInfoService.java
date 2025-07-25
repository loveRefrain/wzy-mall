package com.wzy.mall.order.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.wzy.common.utils.PageUtils;
import com.wzy.mall.order.entity.PaymentInfoEntity;

import java.util.Map;

/**
 * 支付信息表
 *
 * @author dpb
 * @email dengpbs@163.com
 * @date 2021-11-24 19:48:00
 */
public interface PaymentInfoService extends IService<PaymentInfoEntity> {

    PageUtils queryPage(Map<String, Object> params);
}

