package com.bagdad.compwebapp.controller;
import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bagdad.compwebapp.model.Product;
import com.bagdad.compwebapp.service.productService;
@RestController
public class productController {
    @Autowired
    productService service;
    @GetMapping("/products")
    public List<Product> getprod(){
        return service.getprod();
    }
    @GetMapping("/products/{prodId}")
    public Product getproductID(@PathVariable int prodId){
        return service.getproductID(prodId);
    }
    @PostMapping("/products")
    public void addproduct(@RequestBody Product prod){
        service.addproduct(prod);
    }
    @PutMapping("/products")
    public void updateprod(@RequestBody Product prod){
        service.updateprod(prod);
    }
    @DeleteMapping("/products/{prodId}")
    public void delprod(@PathVariable int prodId ){
        service.delprod(prodId);
    }
}
