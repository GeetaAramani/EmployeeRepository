package com.example.service;

import com.example.entity.Employee;
import com.example.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repo;

    public Employee save(Employee employee){
        return repo.save(employee);
    }

    public List<Employee> getAllEmployees(){
       return repo.findAll();
    }

    public Employee getEmployeeById(long id){
        Employee emp= repo.findById(id).orElse(null);
        return emp;
    }
    public Employee update(Long id,Employee emp){
        Employee existing=repo.findById(id).orElse(null);
        if(existing != null){
            existing.setName(emp.getName());
            existing.setEmail(emp.getEmail());
            existing.setSalary(emp.getSalary());
            return repo.save(existing);
        }
        return null;
    }

    public void deleteEmployee(Long id) {
        repo.deleteById(id);
    }

}
