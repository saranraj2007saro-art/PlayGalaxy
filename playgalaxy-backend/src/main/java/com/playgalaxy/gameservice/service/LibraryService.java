package com.playgalaxy.gameservice.service;

import com.playgalaxy.gameservice.dto.Library;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class LibraryService {
    ArrayList<Library> list=new ArrayList<>();
    public void addMylib(Library library)
    {
        list.add(library);
    }

    public ArrayList<Library> getmylib()
    {
        return list;
    }

     public void removelib(Library library)
     {
         list.removeIf(l->l.getLib_id()==library.getLib_id());
     }

    }
