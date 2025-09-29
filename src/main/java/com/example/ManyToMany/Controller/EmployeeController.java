package com.example.ManyToMany.Controller;

import com.example.ManyToMany.Model.Employee;
import com.example.ManyToMany.Service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class EmployeeController {

    @Autowired
    private EmployeeService employeeservice;

    @GetMapping("/get")
    public List<Employee> getAllEmployee(){
        return employeeservice.getAllEmployee();
    }
    @PostMapping("/add")
    public Employee addEmployee(@RequestBody Employee employee){
        return employeeservice.addEmployee(employee);
    }
    @DeleteMapping("/del/{id}")
    public String delEmployee (@PathVariable Long id){
        return employeeservice.delEmployee(id);
    }


}
