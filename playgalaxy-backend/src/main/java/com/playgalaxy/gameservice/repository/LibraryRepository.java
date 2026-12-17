package com.playgalaxy.gameservice.repository;

import com.playgalaxy.gameservice.dto.Library;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface LibraryRepository extends MongoRepository<Library, Integer> {
}