package com.example.demo.services;

import com.example.demo.documents.Movie;
import com.example.demo.documents.User;
import com.example.demo.dtos.Response;
import com.example.demo.repos.MovieRepository;
import com.example.demo.repos.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@Service
public class TestService {

    private UserRepository userRepository;

    private MovieRepository movieRepository;


    public TestService(
            UserRepository userRepository,
            MovieRepository movieRepository
    ) {
        this.userRepository = userRepository;
        this.movieRepository = movieRepository;
    }

    @Async("ioExecutor")
    public CompletableFuture<List<User>> fetchUsers() {
        System.out.println(Thread.currentThread().getName());
        System.out.println("isVirtual " +Thread.currentThread().isVirtual());
        return CompletableFuture.completedFuture(userRepository.findAll());
    }

    @Async("ioExecutor")
    public CompletableFuture<List<Movie>> fetchMovies() {
        System.out.println(Thread.currentThread().getName());
        System.out.println("isVirtual " +Thread.currentThread().isVirtual());
        return CompletableFuture.completedFuture(movieRepository.findAll());
    }
}
