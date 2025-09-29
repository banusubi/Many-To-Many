package com.example.ManyToMany.Service;

import com.example.ManyToMany.Model.Employee;
import com.example.ManyToMany.Repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {
    @Autowired
    private EmployeeRepository employeerepository;

    public List<Employee> getAllEmployee() {
        return employeerepository.findAll();
    }

    public Employee addEmployee(Employee employee) {
        return employeerepository.save(employee);
    }

    public String delEmployee(Long id) {
        employeerepository.deleteById(id);
        return "Delete Success";
    }

}
