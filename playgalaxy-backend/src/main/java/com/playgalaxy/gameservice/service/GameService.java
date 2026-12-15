package com.playgalaxy.gameservice.service;

import com.playgalaxy.gameservice.dto.Game;
import org.springframework.stereotype.Service;

import java.util.ArrayList;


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
