package com.example.springboot_CURD.Service.Impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.springboot_CURD.DAO.CustomerRepository;
import com.example.springboot_CURD.Service.CustomerService;
import com.example.springboot_CURD.model.CustomerBean;

@Service
public class CustomerServiceImpl implements CustomerService {
	
	@Autowired
	CustomerRepository customerRepository;

	@Override
	public Optional<CustomerBean> findById(Integer id) {
		return customerRepository.findById(id);
	}

	@Override
	public List<CustomerBean> findAll() {
		return (List<CustomerBean>) customerRepository.findAll();
	}

	@Override
	public CustomerBean save(CustomerBean bean) {
		return customerRepository.save(bean);
	}

	@Override
	public CustomerBean update(CustomerBean bean) {
		return customerRepository.save(bean);
	}

	@Override
	public void deleteById(Integer id) {
		customerRepository.deleteById(id);
	}
	

}
