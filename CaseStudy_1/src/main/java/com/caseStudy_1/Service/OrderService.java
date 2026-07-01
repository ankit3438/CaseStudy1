package com.caseStudy_1.Service;


import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

import org.springframework.stereotype.Service;

import com.caseStudy_1.Processes.CouponValidator;
import com.caseStudy_1.Processes.DeliverychartCaluclator;
import com.caseStudy_1.Processes.ReserveInventiory;

@Service
public class OrderService {

    public String getOrderDetails() throws InterruptedException, ExecutionException {
        // Implement your logic to retrieve order details based on the parameter

        CompletableFuture<String> couponValueFuture = CouponValidator.calculateCouponValue();
        CompletableFuture<String> deliveryChartFuture = DeliverychartCaluclator.calculateDeliveryChart();   
        CompletableFuture<String> inventoryReservationFuture = ReserveInventiory.reserveInventiory();

        CompletableFuture.allOf(couponValueFuture, deliveryChartFuture, inventoryReservationFuture)
                .join();

        return "order details"+couponValueFuture.get() + deliveryChartFuture.get() + inventoryReservationFuture.get();

    }
}
