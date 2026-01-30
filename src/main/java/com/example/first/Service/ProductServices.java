package com.example.first.Service;
import com.example.first.Model.Products;
import com.example.first.Repository.Productrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class ProductServices {
    //ArrayList<Products> list = new ArrayList<>();
    @Autowired
    Productrepo pr;

    public ProductServices() {
//        list.add(new Products(1, "ram", 50));
//        list.add(new Products(2, "sam", 20));
//        list.add(new Products(3, "raju", 15));
    }
    public List<Products> getProducts() {
        return pr.findAll();
    }

    public Products getbyid(int id) {
        return pr.findById(id).orElse(null);
    }

    public void addProduct(Products p){
        pr.save(p);
    }
}
