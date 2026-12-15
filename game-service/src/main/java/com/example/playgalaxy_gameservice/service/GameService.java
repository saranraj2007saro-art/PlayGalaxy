package com.example.playgalaxy_gameservice.service;

import com.example.playgalaxy_gameservice.dto.Game;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;

import static java.lang.String.valueOf;

@Service
public class GameService {
    ArrayList<Game> list = new ArrayList<>();
    public ArrayList<Game> getGameDetails() {
        return list;
    }
    public void addGame(Game game)
    {
        list.add(game);
    }
    public void removeGame(Game game)
    {
        list.removeIf(g -> g.getGameId() == game.getGameId());
    }
}
