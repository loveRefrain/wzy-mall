package com.wzy.mall.order.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.wzy.common.utils.PageUtils;
import com.wzy.mall.order.entity.RefundInfoEntity;

import java.util.Map;

/**
 * 退款信息
 *
 * @author dpb
 * @email dengpbs@163.com
 * @date 2021-11-24 19:48:00
 */
public interface RefundInfoService extends IService<RefundInfoEntity> {

    PageUtils queryPage(Map<String, Object> params);
}

