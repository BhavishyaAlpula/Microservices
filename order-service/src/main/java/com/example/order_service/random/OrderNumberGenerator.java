package com.example.order_service.random;

import java.util.UUID;

public class OrderNumberGenerator {

        public static String generateOrderNumber() {
            return "ORD-" + UUID.randomUUID()
                    .toString()
                    .substring(0, 8)
                    .toUpperCase();
        }

}
