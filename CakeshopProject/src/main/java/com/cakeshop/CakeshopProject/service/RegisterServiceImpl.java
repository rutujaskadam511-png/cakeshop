package com.cakeshop.CakeshopProject.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.cakeshop.CakeshopProject.exception.ResourceNotFoundException;
import com.cakeshop.CakeshopProject.model.Register;
import com.cakeshop.CakeshopProject.repository.RegisterRepository;

@Service
public class RegisterServiceImpl implements RegisterService {

	@Autowired
	@Qualifier("regRepo")
    private RegisterRepository regRepo;
	@Override
	public Register insert(Register r) {
		// TODO Auto-generated method stub
		return regRepo.save(r);
	}

	@Override
	public void delete(int id) {
		Register r=regRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not found"+id));
		regRepo.deleteById(id);
	}

	@Override
	public Register update(int id, Register r) {
		Register rold=regRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not found"+id));
		rold.setAddress(r.getAddress());
		rold.setCity(r.getCity());
		rold.setGender(r.getGender());
		rold.setMobile(r.getMobile());
		rold.setName(r.getName());
		rold.setPassword(r.getPassword());
		return regRepo.save(rold);
	}

	@Override
	public Register search(int id) {
		Register rold=regRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not found"+id));
		return rold;
	}

	@Override
	public List<Register> getAll() {
		// TODO Auto-generated method stub
		return regRepo.findAll();
	}

	@Override
	public List<Register> login(String emailid, String password) {
		// TODO Auto-generated method stub
		return regRepo.findAllByEmailidAndPassword(emailid, password);
	}

	@Override
	public Register searchbyemail(String emailid) {
		// TODO Auto-generated method stub
		return regRepo.findByEmailid(emailid);
	}

}
