package com.cakeshop.CakeshopProject.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.cakeshop.CakeshopProject.exception.ResourceNotFoundException;
import com.cakeshop.CakeshopProject.model.Cart;
import com.cakeshop.CakeshopProject.model.Feedback;
import com.cakeshop.CakeshopProject.repository.CartRepository;

@Service
public class CartServiceImpl implements CartService{
    @Autowired
	@Qualifier("cartRepo")
    private CartRepository cartRepo;
	@Override
	public Cart insert(Cart r) {
		// TODO Auto-generated method stub
		return cartRepo.save(r);
	}

	@Override
	public void delete(int id) {
		Cart r=cartRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not found"+id));
		cartRepo.deleteById(id);		
	}

	@Override
	public Cart update(int id, Cart r) {
		Cart rold=cartRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not found"+id));
		rold.setAmount(r.getAmount());
		rold.setCategory(r.getCategory());
		rold.setEmailid(r.getEmailid());
		rold.setPname(r.getPname());
		rold.setPrice(r.getPrice());
		rold.setQuantity(r.getQuantity());
		return cartRepo.save(rold);
	}

	@Override
	public Cart search(int id) {
		Cart rold=cartRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not found"+id));
		return rold;
	}

	@Override
	public List<Cart> getAll() {
		// TODO Auto-generated method stub
		return cartRepo.findAll();
	}
	 @Override
		public List<Cart>  findAllByEmailid(String emailid) {
			// TODO Auto-generated method stub
			return cartRepo.findAllByEmailid(emailid);
		}

}
