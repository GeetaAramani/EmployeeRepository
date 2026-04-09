package com.example.controller;

import com.example.entity.Employee;
import com.example.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    @PostMapping("/create")
    public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee){
        Employee emp=service.save(employee);
        return new ResponseEntity<>(emp, HttpStatus.CREATED);
    }

    @GetMapping("/getAllEmployees")
    public ResponseEntity<List<Employee>> getAllEmployees(){
        List<Employee> emps=service.getAllEmployees();
        return new ResponseEntity<>(emps , HttpStatus.OK);
    }

    @GetMapping("/getSingleEmployee/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable long id){
        Employee emp=service.getEmployeeById(id);
        return new ResponseEntity<>(emp , HttpStatus.OK);
    }

    @PutMapping("/updateEmployee")
    public ResponseEntity<Employee> updateEmployee(@RequestBody Employee emp , @PathVariable long id){
        Employee existed=service.update(id , emp);
        return new ResponseEntity<>(existed , HttpStatus.OK);
    }

    @DeleteMapping("/deleteEmployee/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable long id){
        service.deleteEmployee(id);
        return ResponseEntity.noContent().build();


    }




}
