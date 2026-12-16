package com.playgalaxy.gameservice.controller;

import com.playgalaxy.gameservice.dto.Category;
import com.playgalaxy.gameservice.service.CategoryService;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api")
public class CategoryController {
    ArrayList<Category>list=new ArrayList<>();
    CategoryService c1=new CategoryService();

    @GetMapping("/getallcategory")
    public ArrayList<Category> getCategory()
    {
        list=c1.getcategory();
        return list;
    }

    @PostMapping("/addCategory")
    public String addcategory(@RequestBody Category category)
    {
        c1.addcategory(category);
        return "Category Added Successfully";
    }

    @DeleteMapping("/deletecategory")
    public String remcategory(@RequestBody Category category)
    {
        c1.removecategory(category);
        return "Category Removed Successfully";
    }
}
