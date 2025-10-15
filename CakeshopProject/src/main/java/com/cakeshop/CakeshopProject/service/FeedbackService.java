package com.cakeshop.CakeshopProject.service;



import java.util.List;

import com.cakeshop.CakeshopProject.model.Feedback;



public interface FeedbackService {
	Feedback insert(Feedback r);
	void delete(int id);
	Feedback search(int id);
	Feedback update(int id,Feedback r);
	List<Feedback> getAll();
	List<Feedback>  findAllByEmailid(String emailid);
	

}


