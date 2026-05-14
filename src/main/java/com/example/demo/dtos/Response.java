package com.example.demo.dtos;

import com.example.demo.documents.Movie;
import com.example.demo.documents.User;

import java.util.List;

public record Response(
        List<User> users,
        List<Movie> movies
) {
}
