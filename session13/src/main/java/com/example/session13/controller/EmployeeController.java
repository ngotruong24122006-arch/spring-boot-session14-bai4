package com.example.session13.controller;

import com.example.session13.dto.request.EmployeeCreateDTO;
import com.example.session13.entity.Employee;
import com.example.session13.serivce.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Employee> create(

            @ModelAttribute EmployeeCreateDTO dto
    ){

        Employee employee = employeeService.create(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(employee);

    }

}
