package com.caseStudy_1.Processes;

import java.util.concurrent.CompletableFuture;

import org.springframework.scheduling.annotation.Async;

public class DeliverychartCaluclator {

    @Async
    public static CompletableFuture<String> calculateDeliveryChart() {
        return CompletableFuture.completedFuture("delivery chart calculated");
    }

}
