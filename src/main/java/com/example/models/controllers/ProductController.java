package com.example.models.controllers;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/products/")

public class ProductController {
    @GetMapping("products/")
    public void getAllProducts(){

    }
    @GetMapping("{id}")
    public String getProductById(@PathVariable("id") long id){
        return "the product id is " + id;
    }
    @DeleteMapping("{id}")
    public void deleteProductById(){

    }
    @PutMapping("{id}")
    public void updateProductById(){

    }
    @PostMapping()
    public String createProduct(){
        return "The product was created";
    }

}
