package com.bagdad.compwebapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data// this is method in from lombok which create getter and setter for those private variable 
@NoArgsConstructor
@Entity
public class Product {
    @Id // every table need to have a primary key 
    private int prodId ;
    private String prodName;
    private int price ;

}
