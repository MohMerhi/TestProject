package com.example.demo.Services;

import com.example.demo.DTOs.CustomerDTO;
import com.example.demo.models.Customer;

import java.util.List;
import java.util.Map;

public interface CustomerService {
    CustomerDTO getCustomer(int id);
    List<CustomerDTO> getAllCustomers();
    int addCustomer(Map<String,Object>  customer);
    int updateCustomer(Map<String,Object> customerDTOMap, int id);
    void deleteCustomer(int id);
}
