package com.starbucks.barista_api.service;

import com.starbucks.barista_api.model.Employee;
import com.starbucks.barista_api.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    public List<Employee> getActiveEmployees() {
        return employeeRepository.findByActiveTrue();
    }

    public Optional<Employee> getEmployeeById(Long id) {
        return employeeRepository.findById(id);
    }

    public Employee createEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    public Employee updateEmployee(Long id, Employee updated) {
        return employeeRepository.findById(id).map(employee -> {
            employee.setName(updated.getName());
            employee.setRole(updated.getRole());
            employee.setEmail(updated.getEmail());
            employee.setPhone(updated.getPhone());
            employee.setActive(updated.getActive());
            employee.setShift(updated.getShift());
            return employeeRepository.save(employee);
        }).orElseThrow(() -> new RuntimeException("Empleado no encontrado"));
    }

    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }
}