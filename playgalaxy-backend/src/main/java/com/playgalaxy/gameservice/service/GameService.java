package com.playgalaxy.gameservice.service;

import com.playgalaxy.gameservice.dto.Game;
import com.playgalaxy.gameservice.repository.GameRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class GameService {

    @Autowired
    GameRepository gameRepository;
    public List<Game> getGameDetails() {
        return gameRepository.findAll();
    }
    public void addGame(Game game)
    {
        gameRepository.save(game);
    }
    public void removeGame(Game game)
    {
        gameRepository.deleteById(game.getGameId());
    }
}
