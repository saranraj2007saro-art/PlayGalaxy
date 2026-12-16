package com.playgalaxy.gameservice.repository;

import com.playgalaxy.gameservice.dto.Game;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface GameRepository extends MongoRepository<Game, Integer> {
}