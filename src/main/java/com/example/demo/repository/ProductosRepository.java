package com.example.demo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Productos;

@Repository
public interface ProductosRepository extends MongoRepository<Productos, String> {
    
}