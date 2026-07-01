package com.caseStudy_1.Processes;

import java.util.concurrent.CompletableFuture;

import org.springframework.scheduling.annotation.Async;

public class CouponValidator {

    @Async
    public static CompletableFuture<String> calculateCouponValue() {
        return CompletableFuture.completedFuture("coupon value calculated");
    }

}
