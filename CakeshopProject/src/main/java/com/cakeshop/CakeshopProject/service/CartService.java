package com.cakeshop.CakeshopProject.service;

import java.util.List;

import com.cakeshop.CakeshopProject.model.Cart;

public interface CartService {
	Cart insert(Cart r);
	void delete(int id);
	Cart update(int id,Cart r);
	Cart search(int id);
	List<Cart>getAll();
	List<Cart> findAllByEmailid(String emailid);


}
