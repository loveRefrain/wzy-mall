package com.wzy.mall.service;

import com.wzy.mall.dto.SeckillSkuRedisDto;

import java.util.List;

public interface SeckillService {
    void uploadSeckillSku3Days();

    List<SeckillSkuRedisDto> getCurrentSeckillSkus();

    SeckillSkuRedisDto getSeckillSessionBySkuId(Long skuId);

    String kill(String killId, String code, Integer num);
}
