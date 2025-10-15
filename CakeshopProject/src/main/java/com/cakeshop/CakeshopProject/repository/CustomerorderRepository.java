package com.cakeshop.CakeshopProject.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cakeshop.CakeshopProject.model.Customerorder;

@Repository
@Qualifier("customerorderRepo")

		public interface CustomerorderRepository extends JpaRepository<Customerorder,Integer>{
		List<Customerorder> findAllByEmailid(String emailid);
	}

