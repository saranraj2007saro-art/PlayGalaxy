package com.playgalaxy.community.news.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NewsController {
    @GetMapping("/api/news/test")
    public String testNews()
    {
        return "Gaming News API is Working";
    }
}
