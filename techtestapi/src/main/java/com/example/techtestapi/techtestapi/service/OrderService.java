package com.example.techtestapi.techtestapi.service;

import com.example.techtestapi.techtestapi.entity.Orders;
import java.util.List;

public interface OrderService {

    Orders saveOrder(Orders order);

    Orders fetchOrderById(String orderNo);

    List<Orders> fetchOrderList();

    List<Orders> fetchOrderList(Integer pageNumber, Integer pageSize);

    Orders updateOrder(Orders order, String orderNo);

    void deleteOrderById(String orderNo);
}
