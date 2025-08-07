package com.example.demo.Services;

import com.example.demo.DTOs.CustomerDTO;
import com.example.demo.models.Customer;
import com.example.demo.DTOs.CustomerMapper;
import com.example.demo.repositories.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service


public class CustomerServiceImpl implements CustomerService {
    private final CustomerMapper customerMapper;
    private final CustomerRepository customerRepository;
    private final BaseService baseService;


    @Override
    public CustomerDTO getCustomer(int id){
        Customer customer = customerRepository.findById(id).orElse(null);
        return customerMapper.toCustomerDTO(customer);

    }
    @Override
    public List<CustomerDTO> getAllCustomers(){
        return customerRepository.findAll()
                .stream()
                .map(customerMapper::toCustomerDTO)
                .collect(Collectors.toList());
    }
    @Override
    public int addCustomer(Map<String,Object> customerMap){
        Customer customer = new Customer();
        baseService.updateEntity(customerMap,customer,Customer.class);
        customer.setId(null);
        customerRepository.save(customer);
        return customer.getId();
    }
    public int updateCustomer(Map<String,Object> customerDTOMap, int id){
        Customer customer = customerRepository.findById(id).orElseThrow(() -> new RuntimeException("Customer not found"));
        baseService.updateEntity(customerDTOMap,customer,Customer.class);
        customerRepository.save(customer);
        return customer.getId();
    }
    public void deleteCustomer(int id){
        customerRepository.deleteById(id);
    }
}
