package com.example.techtestapi.techtestapi.controller;

import com.example.techtestapi.techtestapi.entity.Orders;
import com.example.techtestapi.techtestapi.service.OrderService;
import java.util.List;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController

public class OrderController {
    @Autowired private OrderService orderService;

    @PostMapping("/orders")
    public Orders saveOrder(@Valid @RequestBody Orders order)
    {
        return orderService.saveOrder(order);
    }

    @GetMapping("/orders/{orderNo}")
    public Orders fetchOrderById(@PathVariable String orderNo)
    {
        return orderService.fetchOrderById(orderNo);
    }

    @GetMapping("/orders")
    public List<Orders> fetchOrderList()
    {
        return orderService.fetchOrderList();
    }

    @GetMapping("/orders/{pageNumber}/{pageSize}")
    public List<Orders> fetchOrderList(@PathVariable Integer pageNumber, @PathVariable Integer pageSize)
    {
        return orderService.fetchOrderList(pageNumber, pageSize);
    }

    @PutMapping("/orders/{orderNo}")
    public Orders  updateItem(@RequestBody Orders order, @PathVariable String orderNo)
    {
        return orderService.updateOrder(order, orderNo);
    }

    @DeleteMapping("/orders/{orderNo}")
    public String deleteItemById(@PathVariable String orderNo)
    {
        orderService.deleteOrderById(orderNo);
        return "Deleted Successfully";
    }
}
