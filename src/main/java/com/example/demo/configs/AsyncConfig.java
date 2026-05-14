package com.example.demo.configs;

import org.jspecify.annotations.Nullable;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.task.SimpleAsyncTaskExecutor;
import org.springframework.scheduling.annotation.AsyncConfigurer;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import java.util.concurrent.Executor;

@EnableAsync
@Configuration
public class AsyncConfig implements AsyncConfigurer {

    @Bean("ioExecutor")
    public Executor ioExecutor() {
        var pool = new SimpleAsyncTaskExecutor("io-thread-");

        pool.setVirtualThreads(true);

        return pool;
    }

    @Bean("cpuExecutor")
    public Executor cpuExecutor() {
        var cores = Runtime.getRuntime().availableProcessors();

        var pool = new ThreadPoolTaskExecutor();
        pool.setCorePoolSize(cores);
        pool.setMaxPoolSize(cores);
        pool.setQueueCapacity(cores * 20);
        pool.setThreadNamePrefix("cpu-");
        pool.initialize();

        return pool;
    }

    @Override
    public @Nullable Executor getAsyncExecutor() {
        return ioExecutor();
    }
}
