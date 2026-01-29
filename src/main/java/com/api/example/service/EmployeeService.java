package com.api.example.service;

import com.api.example.dto.EmployeeDto;
import com.api.example.entity.Employee;
import com.api.example.exceptions.ResourceNotFound;
import com.api.example.repository.EmployeeRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public void saveEmployee(EmployeeDto employeeDto) {
        Employee e = new Employee();
        BeanUtils.copyProperties(employeeDto, e);
        employeeRepository.save(e);
    }

    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }

    public EmployeeDto updateEmployee(long id, EmployeeDto dto) {
        Employee employee = employeeRepository.findById(id).get();
        employee.setName(dto.getName());
        employee.setEmail(dto.getEmail());
        employee.setMobile(dto.getMobile());

        Employee savedEmployee = employeeRepository.save(employee);

        EmployeeDto employeeDto = new EmployeeDto();
        BeanUtils.copyProperties(savedEmployee, employeeDto); // FIXED
        return employeeDto; // FIXED
    }

    public List<Employee> getAllEmployees() {
         List<Employee> employees = employeeRepository.findAll();
         return employees;
    }

    public Employee getEmployeeBYId(long id) {

        Employee employee = employeeRepository.findById(id).orElseThrow(
                        () -> new ResourceNotFound("Record not found")
                );

        return employee;
    }

}

