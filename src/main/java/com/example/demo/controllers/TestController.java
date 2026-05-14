package com.example.demo.controllers;

import com.example.demo.dtos.Response;
import com.example.demo.services.TestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

@RestController
public class TestController {

    TestService service;

    Executor cpu;

    @Autowired
    public TestController(
            @Qualifier("cpuExecutor")
            Executor cpu,
            TestService testService
    ) {
        this.cpu = cpu;
        this.service = testService;
    }

    @GetMapping
    public CompletableFuture<Response> get() {
        var usersFuture = service.fetchUsers();
        var moviesFuture = service.fetchMovies();

        return CompletableFuture.allOf(usersFuture, moviesFuture)
                .thenApplyAsync( result ->{
                    System.out.println(Thread.currentThread().getName());
                    System.out.println("isVirtual " +Thread.currentThread().isVirtual());
                    return new Response(
                        usersFuture.join(),
                        moviesFuture.join()
                    );
                }, cpu);
    }


}
