package com.example.order_service.controller;

import com.example.order_service.entity.Orders;
import com.example.order_service.request.OrdersRequest;
import com.example.order_service.service.OrdersService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrdersService ordersService;

    public OrderController(OrdersService ordersService) {
        this.ordersService = ordersService;
    }

    @GetMapping("/allOrders")
    public List<Orders> getAll() {
        return ordersService.getAllOrders();
    }

    @PostMapping("/order")
    public String placeOrder(@RequestBody OrdersRequest ordersRequest){
        ordersService.placeOrder(ordersRequest);

        return "Order Placed Succesfully";
    }

}