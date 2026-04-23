package com.example.AbdimalikSpringExam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
public class ProductController {

    @Autowired
    productsService prodSer;

    @PostMapping("/products")
    public void add(){
        prodSer.addProduct();
    }

    @GetMapping("/products")
    public ArrayList<products> getAllEmployee() {
        return prodSer.findAllproducts();
    }

    @DeleteMapping("/products/{id}")
    public void deleteProdByID(@PathVariable long id) {
        prodSer.deleteProdByID(id);
    }
}
