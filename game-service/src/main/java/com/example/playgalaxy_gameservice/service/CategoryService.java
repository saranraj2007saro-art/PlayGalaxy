package com.example.playgalaxy_gameservice.service;

import com.example.playgalaxy_gameservice.dto.Category;

import java.util.ArrayList;

public class CategoryService {

    ArrayList<Category> list=new ArrayList<>();

    public ArrayList<Category> getcategory() {
        return list;
    }

    public void addcategory(Category category)
    {
        list.add(category);
    }

    public void removecategory(Category category)
    {
        list.removeIf(c->c.getCat_id()==category.getCat_id());
    }
}
