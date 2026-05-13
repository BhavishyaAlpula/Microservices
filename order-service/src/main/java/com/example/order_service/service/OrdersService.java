package com.example.order_service.service;

import com.example.order_service.dto.OrdersDto;
import com.example.order_service.entity.Orders;
import com.example.order_service.request.OrdersRequest;

import java.util.List;

public interface OrdersService {

    public List<Orders> getAllOrders();

    public Orders placeOrder(OrdersRequest ordersRequest);
}
