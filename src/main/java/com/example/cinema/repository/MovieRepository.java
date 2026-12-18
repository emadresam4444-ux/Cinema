package com.example.cinema.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.cinema.entity.Movie;

public interface MovieRepository extends JpaRepository<Movie, UUID> {
}
