package com.example.demo.configs;

import com.example.demo.documents.Movie;
import com.example.demo.documents.User;
import com.example.demo.repos.MovieRepository;
import com.example.demo.repos.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(
            UserRepository userRepository,
            MovieRepository movieRepository
    ) {
        return args -> {
            userRepository.deleteAll();
            movieRepository.deleteAll();

            List<User> users = List.of(
                    new User(null, "Alice Nguyen", 24, "alice@example.com"),
                    new User(null, "Bob Tran", 30, "bob@example.com"),
                    new User(null, "Charlie Le", 28, "charlie@example.com"),
                    new User(null, "Diana Pham", 22, "diana@example.com")
            );

            List<Movie> movies = List.of(
                    new Movie(null, "Inception", "A thief enters dreams to steal secrets."),
                    new Movie(null, "Interstellar", "Explorers travel through a wormhole to save humanity."),
                    new Movie(null, "The Matrix", "A hacker discovers reality is a simulated world."),
                    new Movie(null, "Parasite", "A poor family infiltrates a wealthy household."),
                    new Movie(null, "Spirited Away", "A girl enters a mysterious spirit world.")
            );

            userRepository.saveAll(users);
            movieRepository.saveAll(movies);

            System.out.println("Inserted sample users: " + userRepository.count());
            System.out.println("Inserted sample movies: " + movieRepository.count());
        };
    }
}