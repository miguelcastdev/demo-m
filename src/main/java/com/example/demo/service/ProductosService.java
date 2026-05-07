package com.example.demo.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.model.Productos;
import com.example.demo.repository.ProductosRepository;

@Service
public class ProductosService {
    @Autowired
	private ProductosRepository repo;
    @Autowired
	private MongoTemplate mongoTemplate;

    public List<Productos> getAll() {
		return repo.findAll();
	}

    public Iterable<Productos> searchByName(@PathVariable String name) {
        Query query = new Query();
		query.addCriteria(Criteria.where("name").regex("^"+name));
        List<Productos> resources = mongoTemplate.find(query, Productos.class);
		return resources;
    }

    public void add(Productos resource){
        repo.save(resource);
    }

    public void update(Productos resource, String id){
        repo.findById(id).get();
		resource.setId(id);
		repo.save(resource);
    }

    public void delete(String id){
        repo.findById(id).get();
		repo.deleteById(id);
    }
}
