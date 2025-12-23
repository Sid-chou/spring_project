package com.bagdad.compwebapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;
import com.bagdad.compwebapp.model.Product;
import com.bagdad.compwebapp.repository.ProductRepo;
@Service
public class productService {
    @Autowired
    ProductRepo repo;
    // List<product> products = new ArrayList<>( Arrays.asList
    // (new product (101,"Iphone",50000), 
    // new product(102,"Cannon camera ",90000)));   
    
    public List<Product> getprod(){
        return repo.findAll();
    }

    public Product getproductID(int prodId){
        return repo.findById(prodId).orElse(new Product());
    }
    public void addproduct(Product prod){
        repo.save(prod);
    }

    public void updateprod(Product prod) {
       repo.save(prod);
    }

    public void delprod(int prodId) {
       repo.deleteById(prodId);
    }
}
