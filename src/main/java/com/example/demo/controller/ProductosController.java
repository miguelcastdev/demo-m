package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.service.ProductosService;
import com.example.demo.model.Productos;

@RestController
@RequestMapping("productos")
public class ProductosController {
	//
    @Autowired
	private ProductosService service;
	private final MongoTemplate mongoTemplate;

    @Autowired
    public ProductosController(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
		//
    }
	@GetMapping()
	public Iterable<Productos> getAll() {
		return service.getAll();
	}
	
	@GetMapping("{name}")
	public Iterable<Productos> searchByName(@PathVariable String name) {
		return service.searchByName(name);
	}
	//
	public List<Productos> getProductos() {
    return mongoTemplate.findAll(Productos.class, "productos");
}
	
	@PostMapping()
	public ResponseEntity<?> add(@RequestBody Productos resource) {
		service.add(resource);
		return new ResponseEntity<String>("Saved record", HttpStatus.OK);
	}
	
	@PutMapping("{id}")
	public ResponseEntity<?> update(@RequestBody Productos resource, @PathVariable String id) {
		service.update(resource, id);
		return new ResponseEntity<String>("Updated record", HttpStatus.OK);
	}
	
	@DeleteMapping("{id}")
	public ResponseEntity<?> delete(@PathVariable String id) {
		service.delete(id);
		return new ResponseEntity<String>("Deleted record", HttpStatus.OK);
	}
}
