package com.example.springboot_CURD.DAO;
import org.springframework.data.repository.CrudRepository;

import com.example.springboot_CURD.model.CustomerBean;

public interface CustomerRepository extends CrudRepository<CustomerBean, Integer>{

}
