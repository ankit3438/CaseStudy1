package com.caseStudy_1.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.caseStudy_1.Service.OrderService;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/first")
public class first_controller {

    @Autowired
    OrderService orderService;

    @GetMapping("/order")
    public String getMethodName() throws InterruptedException, ExecutionException {
        return orderService.getOrderDetails();
    }

}
