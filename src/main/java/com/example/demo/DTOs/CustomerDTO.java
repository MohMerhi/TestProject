package com.example.demo.DTOs;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data

public class CustomerDTO {
    private Integer id;
    private String firstName;
    private String lastName;
    private Integer age;
    private Integer phoneNumber;
}
