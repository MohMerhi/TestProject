package com.example.demo.repositories;

import com.example.demo.models.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {

    @Query(value = "Select first_name from customers", nativeQuery = true)
    List<String> findFirstNames(); //native

    Customer findCustomerById(int id);


    List<Customer> findCustomersByFirstName(String firstName);

    List<Customer> findCustomersByLastName(String lastName);

    List<Customer> findCustomersByAgeGreaterThan(int age);

    List<Customer> findCustomersByAgeLessThan(int age);

    void deleteCustomersByFirstName(String firstName);

    List<Customer> findCustomersByPhoneNumberNotNull();

    @Query(value = "Select c.firstName from Customer c where c.age > :age")
    List<String> findCustomerByNameWithAgeGreaterThan(@Param("age") int age);

    @Query(value = "Select concat(c.firstName,' ',c.lastName) from Customer c join Order o on c.id = o.customer.id join Product p on p.id = o.product.id where p.name = :name")
    List<String> findCustomerByNameWithProductName(@Param("name") String name);
}
