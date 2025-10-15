package com.cakeshop.CakeshopProject.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.cakeshop.CakeshopProject.exception.ResourceNotFoundException;
import com.cakeshop.CakeshopProject.model.Customerorder;
import com.cakeshop.CakeshopProject.repository.CustomerorderRepository;
@Service
public class CustomerorderServiceImpl implements CustomerorderService {
	@Autowired
	@Qualifier("customerorderRepo")
    private CustomerorderRepository customerorderRepo;
	@Override
	public Customerorder insert(Customerorder r) {
		// TODO Auto-generated method stub
        return customerorderRepo.save(r);
	}

	@Override
	public void delete(int id) {
		Customerorder r=customerorderRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not Found"+id));
		customerorderRepo.deleteById(id);
		
	}

	@Override
	public Customerorder update(int id, Customerorder r) {
		Customerorder rold=customerorderRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not Found"+id));
		rold.setAmount(r.getAmount());
		rold.setEmailid(r.getEmailid());
		rold.setOrderdate(r.getOrderdate());
		
		rold.setOrderstatus(r.getOrderstatus());
		rold.setOrdertime(r.getOrdertime());
		rold.setPname(r.getPname());
		rold.setPrice(r.getPrice());
		rold.setQuantity(r.getQuantity());
		return customerorderRepo.save(rold);
	}

	@Override
	public Customerorder search(int id) {
		Customerorder rold=customerorderRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not Found"+id));
		return rold;
	}

	@Override
	public List<Customerorder> getAll() {
		// TODO Auto-generated method stub
		return customerorderRepo.findAll();
	}

	@Override
	public List<Customerorder> findAllByEmailid(String emailid) {
		// TODO Auto-generated method stub
		return customerorderRepo.findAllByEmailid(emailid);
	}

	
}