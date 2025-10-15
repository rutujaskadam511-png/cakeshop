package com.cakeshop.CakeshopProject.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.cakeshop.CakeshopProject.exception.ResourceNotFoundException;
import com.cakeshop.CakeshopProject.model.Product;
import com.cakeshop.CakeshopProject.repository.ProductRepository;
@Service
public class ProductServiceImpl implements ProductService {
	
	@Autowired
	@Qualifier("productRepo")
    private ProductRepository productRepo;
	@Override
	public Product insert(Product r) {
		// TODO Auto-generated method stub
		return productRepo.save(r);
	}

	@Override
	public void delete(int id) {
		Product r=productRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not found"+id));
		productRepo.deleteById(id);		
	}

	@Override
	public Product update(int id, Product r) {
		Product rold=productRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not found"+id));
		rold.setCategory(r.getCategory());
		rold.setDescription(r.getDescription());
		rold.setImage(r.getImage());
		rold.setPname(r.getPname());
		rold.setPrice(r.getPrice());
		rold.setQuantity(r.getQuantity());
		return productRepo.save(rold);
	}

	@Override
	public Product search(int id) {
		Product rold=productRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not found"+id));
		return rold;
	}

	@Override
	public List<Product> getAll() {
		// TODO Auto-generated method stub
		return productRepo.findAll();
	}
	@Override
	public List<Product> findAllByCategory(String category) {
		// TODO Auto-generated method stub
		return productRepo.findAllByCategory(category);
	}

}
