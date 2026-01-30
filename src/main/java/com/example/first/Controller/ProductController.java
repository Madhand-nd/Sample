package com.example.first.Controller;

import com.example.first.Model.Products;
import com.example.first.Service.ProductServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


import java.util.ArrayList;
import java.util.List;

@RestController
public class ProductController {

    @Autowired
    ProductServices ps;

    @RequestMapping("/products")
    public List<Products> getdata(){
        return ps.getProducts();
    }

    @RequestMapping("/products/{id}")
    public Products getProductById(@PathVariable int id){
        return ps.getbyid(id);
    }

    @PostMapping("/products/add")
    public void addProduct(@RequestBody Products pro){
        ps.addProduct(pro);
    }
}
