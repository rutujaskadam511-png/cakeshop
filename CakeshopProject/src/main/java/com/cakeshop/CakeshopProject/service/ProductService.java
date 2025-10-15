package com.cakeshop.CakeshopProject.service;

import java.util.List;

import com.cakeshop.CakeshopProject.model.Product;

public interface ProductService {
	Product insert(Product r);
	void delete(int id);
	Product update(int id,Product r);
	Product search(int id);
	List<Product>getAll();
	List<Product> findAllByCategory(String category);
}
