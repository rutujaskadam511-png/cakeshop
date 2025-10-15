package com.cakeshop.CakeshopProject.service;

import java.util.List;

import com.cakeshop.CakeshopProject.model.Customerorder;

public interface CustomerorderService {
	Customerorder insert(Customerorder r);
	void delete(int id);
	Customerorder update(int id,Customerorder r);
	Customerorder search(int id);
	List<Customerorder>getAll();
	List<Customerorder> findAllByEmailid(String emailid);

}
