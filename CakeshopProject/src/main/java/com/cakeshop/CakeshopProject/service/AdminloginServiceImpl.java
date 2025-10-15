package com.cakeshop.CakeshopProject.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.cakeshop.CakeshopProject.exception.ResourceNotFoundException;
import com.cakeshop.CakeshopProject.model.Adminlogin;
import com.cakeshop.CakeshopProject.model.Register;
import com.cakeshop.CakeshopProject.repository.AdminloginRepository;

@Service
public class AdminloginServiceImpl implements AdminloginService{
	@Autowired
	@Qualifier("admlogRepo")
    private AdminloginRepository admlogRepo;
	@Override
	public Adminlogin insert(Adminlogin r) {
		// TODO Auto-generated method stub
		return admlogRepo.save(r);
	}

	@Override
	public void delete(int id) {
		Adminlogin r=admlogRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not found"+id));
		admlogRepo.deleteById(id);		
	}

	@Override
	public Adminlogin update(int id, Adminlogin r) {
		Adminlogin rold=admlogRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not found"+id));
		rold.setEmailid(r.getEmailid());
		rold.setPassword(r.getPassword());
		return admlogRepo.save(rold);
	}

	@Override
	public Adminlogin search(int id) {
		Adminlogin rold=admlogRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not found"+id));
		return rold;
	}

	@Override
	public List<Adminlogin> getAll() {
		// TODO Auto-generated method stub
		return admlogRepo.findAll();
	}

	@Override
	public List<Adminlogin> login(String emailid, String password) {
		// TODO Auto-generated method stub
		return admlogRepo.findAllByEmailidAndPassword(emailid, password);
	}




	
}
