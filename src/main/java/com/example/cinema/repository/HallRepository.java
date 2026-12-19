package com.example.cinema.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.cinema.entity.Hall;

public interface HallRepository extends JpaRepository<Hall, Long> {
}  
