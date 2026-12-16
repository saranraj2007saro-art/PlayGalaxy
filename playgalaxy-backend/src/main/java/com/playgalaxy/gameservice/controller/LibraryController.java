package com.playgalaxy.gameservice.controller;

import com.playgalaxy.gameservice.dto.Library;
import com.playgalaxy.gameservice.service.LibraryService;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api")
public class LibraryController {
    ArrayList<Library> list=new ArrayList<>();
    LibraryService libraryService=new LibraryService();

    @PostMapping("/addmylibrary")
    public String addlib(@RequestBody Library library)
    {
        libraryService.addMylib(library);
        return "Game added to library";
    }

    @GetMapping("/getmylibrary")
    public ArrayList<Library> getlib()
    {
        list=libraryService.getmylib();
        return list;
    }

    @DeleteMapping("/deletelib")
    public String dellib(@RequestBody Library lib)
    {
        libraryService.removelib(lib);
        return "Game Removed form My Library!!!";
    }

}
