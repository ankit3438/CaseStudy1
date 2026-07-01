package com.caseStudy_1.Processes;

import java.util.concurrent.CompletableFuture;

import org.springframework.scheduling.annotation.Async;

public class ReserveInventiory {

    @Async
    public static CompletableFuture<String> reserveInventiory() {
        return CompletableFuture.completedFuture("inventory reserved");
    }

}
