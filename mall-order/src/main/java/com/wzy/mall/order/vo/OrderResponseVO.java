package com.wzy.mall.order.vo;

import com.wzy.mall.order.entity.OrderEntity;
import lombok.Data;

@Data
public class OrderResponseVO {
    private OrderEntity orderEntity;
    private Integer code; // 0 表示成功  其他表示失败
}
