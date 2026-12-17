package com.playgalaxy.gameservice.repository;

import com.playgalaxy.gameservice.dto.Category;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface CategoryRepository extends MongoRepository<Category, Integer> {
}