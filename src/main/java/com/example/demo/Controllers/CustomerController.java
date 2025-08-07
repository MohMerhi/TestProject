package com.example.demo.Controllers;

import com.example.demo.DTOs.CustomerDTO;
import com.example.demo.Services.CustomerService;
import com.example.demo.repositories.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;
    private final CustomerRepository customerRepository;

    @GetMapping("/{id}")
    public CustomerDTO getCustomer(@PathVariable("id") int id) {
        return customerService.getCustomer(id);
    }

    @PostMapping({"/create-customer"})
    public int createCustomer(@RequestBody Map<String,Object> customerDTOMAP) {
        return customerService.addCustomer(customerDTOMAP);
    }

    @PatchMapping("/edit-customer/{id}")
    public int updateCustomer(@RequestBody Map<String,Object> customerDTOMAP, @PathVariable("id") int id) {
        return customerService.updateCustomer(customerDTOMAP, id);
    }

    @GetMapping
    public List<CustomerDTO> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    @DeleteMapping("/remove-customer/{id}")
    public void deleteCustomer(@PathVariable("id") int id){
        customerService.deleteCustomer(id);
    }
}
