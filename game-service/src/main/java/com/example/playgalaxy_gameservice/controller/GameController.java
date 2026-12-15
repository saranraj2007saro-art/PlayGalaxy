package com.example.playgalaxy_gameservice.controller;

import com.example.playgalaxy_gameservice.dto.Game;
import com.example.playgalaxy_gameservice.service.GameService;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api")
public class GameController {
    GameService g1=new GameService();
    ArrayList<Game>list=new ArrayList<>();
    @GetMapping("/getgameinfo")
    ArrayList<Game> getGame()
    {
        list=g1.getGameDetails();
        return list;

    }

    @PostMapping("/addgame")
    public String endgame(@RequestBody Game game) {
     g1.addGame(game);
     return "Game Added successfully....";
    }

    @DeleteMapping("/removegame")
    public String remgame(@RequestBody Game game)
    {
        g1.removeGame(game);
        return "Game removed Successfully...";
    }
}
