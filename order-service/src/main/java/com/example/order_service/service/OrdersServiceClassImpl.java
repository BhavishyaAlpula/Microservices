package com.example.order_service.service;

import com.example.order_service.client.InventoryClient;
import com.example.order_service.client.ProductClient;
import com.example.order_service.dto.InventoryDto;
import com.example.order_service.dto.OrdersDto;
import com.example.order_service.dto.ProductDto;
import com.example.order_service.entity.Orders;
import com.example.order_service.exception.OrdersNotPresentException;
import com.example.order_service.exception.ProductOutOfStockException;
import com.example.order_service.exception.StockLeftException;
import com.example.order_service.random.OrderNumberGenerator;
import com.example.order_service.repository.OrdersRepository;
import com.example.order_service.request.OrdersRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrdersServiceClassImpl implements OrdersService{

    private final OrdersRepository orderRepo;
    private final InventoryClient inventoryClient;
    private final ProductClient productClient;

    public OrdersServiceClassImpl(
            OrdersRepository orderRepo,
            InventoryClient inventoryClient,
            ProductClient productClient) {

        this.orderRepo = orderRepo;
        this.inventoryClient = inventoryClient;
        this.productClient = productClient;
    }

    @Override
    public List<Orders> getAllOrders() {

        List<Orders> ordersList = orderRepo.findAll();

        if(ordersList.isEmpty()){
            throw new OrdersNotPresentException("No Orders Present");
        }
        return ordersList;
    }

    @Override
    public Orders placeOrder(OrdersRequest ordersRequest) {

        System.out.println(ordersRequest.getProductId());
        System.out.println(ordersRequest.getQuantity());
        InventoryDto inventoryDto =
                inventoryClient.checkStock(ordersRequest.getProductId());


        if (inventoryDto.getQuantity()<=0) {
            throw new ProductOutOfStockException("Product out of stock");
        }
        if(inventoryDto.getQuantity()<ordersRequest.getQuantity()){
            throw new StockLeftException("Only "+inventoryDto.getQuantity()+" Left");
        }

        ProductDto product = productClient.getProduct(ordersRequest.getProductId());

        InventoryDto inventory = new InventoryDto();
        inventory.setProductId(ordersRequest.getProductId());
        inventory.setQuantity(inventoryDto.getQuantity()-ordersRequest.getQuantity());

        inventoryClient.reduceStock(inventory);

        Orders order = new Orders();
        order.setProductId(ordersRequest.getProductId());
        order.setQuantity(ordersRequest.getQuantity());
        order.setPrice(product.getPrice());
        order.setOrderStatus("CREATED");
        order.setOrderNumber(OrderNumberGenerator.generateOrderNumber());

        return orderRepo.save(order);
    }
}
