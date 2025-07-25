package com.wzy.mall.coupon.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.wzy.common.utils.PageUtils;
import com.wzy.mall.coupon.entity.SkuLadderEntity;

import java.util.Map;

/**
 * 商品阶梯价格
 *
 * @author dpb
 * @email dengpbs@163.com
 * @date 2021-11-24 19:50:53
 */
public interface SkuLadderService extends IService<SkuLadderEntity> {

    PageUtils queryPage(Map<String, Object> params);
}

