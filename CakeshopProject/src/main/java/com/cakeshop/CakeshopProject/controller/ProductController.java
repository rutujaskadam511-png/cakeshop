package com.cakeshop.CakeshopProject.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cakeshop.CakeshopProject.model.Product;
import com.cakeshop.CakeshopProject.service.ProductService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin(origins="http://localhost:4200")

@RequestMapping("/api/")
public class ProductController {
	
	@Autowired
	private ProductService es;
	 @GetMapping("/Product")
	    public List<Product> getallemps() {
	        List<Product> ls=es.getAll();
	        return ls;
	    }
	    @PostMapping("/Product")
	    public ResponseEntity<Product> addem(@Valid @RequestBody Product e) {
	    	Product em=es.insert(e);
	        return new ResponseEntity<Product>(em,HttpStatus.CREATED);
	    }   
	    @DeleteMapping("/Product/{id}")
	    public ResponseEntity<Void> del(@PathVariable("id") int id){
	    	es.delete(id);
	        return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
	    }
	    @PutMapping("/Product/{id}")
	    public ResponseEntity<Product> update(@PathVariable("id") int id, @Valid @RequestBody Product emp) {
	    	Product em = es.update(id, emp);
	        return new ResponseEntity<Product>(em, HttpStatus.OK);
	    }
	    @GetMapping("/Product/{id}")
	    public ResponseEntity<Product> search(@PathVariable("id") int id) {
	    	Product em = es.search(id);
	        return new ResponseEntity<Product>(em, HttpStatus.OK);
	    }
}
