package com.example.springboot_CURD.Service;

import java.util.List;
import java.util.Optional;

import com.example.springboot_CURD.model.CustomerBean;

public interface CustomerService {
	Optional<CustomerBean> findById(Integer id);

	List<CustomerBean> findAll();

	CustomerBean save(CustomerBean bean);
	
	CustomerBean update(CustomerBean bean); 

	void deleteById(Integer key);
}
