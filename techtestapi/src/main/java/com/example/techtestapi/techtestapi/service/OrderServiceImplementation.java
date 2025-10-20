package com.example.techtestapi.techtestapi.service;

import com.example.techtestapi.techtestapi.entity.Orders;
import com.example.techtestapi.techtestapi.repository.OrderRepository;
import com.example.techtestapi.techtestapi.entity.Item;
import com.example.techtestapi.techtestapi.repository.ItemRepository;
import java.util.List;
import java.util.Objects;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;

@Service

public class OrderServiceImplementation implements OrderService {
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private ItemRepository itemRepository;

    @Override
    public Orders saveOrder(Orders order)
    {
        Item itemDB = itemRepository.findById(order.getItemId()).get();
        itemDB.setStock(itemDB.getStock() - order.getQty());

        return orderRepository.save(order);
    }

    @Override 
    public Orders fetchOrderById(String orderNo)
    {
        return (Orders) orderRepository.findById(orderNo).get();
    }

    @Override 
    public List<Orders> fetchOrderList()
    {
        return (List<Orders>) orderRepository.findAll();
    }

        @Override 
    public List<Orders> fetchOrderList(Integer pageSize, Integer pageNumber)
    {
        Pageable pageable = PageRequest.of(pageNumber, pageSize);
        Page<Orders> result = orderRepository.findAll(pageable);

        return result.getContent();
    }

    @Override
    public Orders updateOrder(Orders order, String orderNo)
    {
        Orders orderDB = orderRepository.findById(orderNo).get();
        Item itemDB = itemRepository.findById(orderDB.getItemId()).get();

        if (Objects.nonNull(order.getPrice())) {
            orderDB.setPrice(order.getPrice());
        }

        if (Objects.nonNull(order.getQty())) {
            orderDB.setQty(order.getQty());
            itemDB.setStock(itemDB.getStock() - orderDB.getQty());
        }

        if (Objects.nonNull(order.getItemId())) {
            orderDB.setItemId(order.getItemId());
        }

        itemRepository.save(itemDB);

        return orderRepository.save(orderDB);
    }

    // Delete operation
    @Override
    public void deleteOrderById(String orderNo)
    {
        orderRepository.deleteById(orderNo);
    }
}
