package com.api.example.controller;

import com.api.example.dto.APIResponse;
import com.api.example.dto.EmployeeDto;
import com.api.example.entity.Employee;
import com.api.example.service.EmployeeService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/v1/employee")
public class EmployeeController {
    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // POST: http://localhost:8080/api/v1/employee/save
    @PostMapping("/save")
    public ResponseEntity<APIResponse<String>> saveEmployee(@RequestBody EmployeeDto employeeDto) {
        employeeService.saveEmployee(employeeDto);

        APIResponse<String> response = new APIResponse<>();
        response.setMessage("done");
        response.setData("saved");
        response.setStatus(201);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // DELETE: http://localhost:8080/api/v1/employee/delete?id=3
    @DeleteMapping("/delete")
    public ResponseEntity<APIResponse<String>> deleteEmployee(@RequestParam long id) {
        employeeService.deleteEmployee(id);

        APIResponse<String> response = new APIResponse<>();
        response.setMessage("done");
        response.setData("Deleted");
        response.setStatus(200);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    //update=http://localhost:8080/api/v1/employee/update?id=1
    @PutMapping("/update")
    public ResponseEntity<APIResponse<EmployeeDto>> updateEmployee(
            @RequestParam long id,
            @RequestBody EmployeeDto dto
    ) {
         EmployeeDto employeeDto = employeeService.updateEmployee(id, dto);

        APIResponse<EmployeeDto> response = new APIResponse<>();
        response.setMessage("done");
        response.setData(employeeDto);
        response.setStatus(200);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    //Read=http://localhost:8080/api/v1/employee/all
    @GetMapping("/all")
    public ResponseEntity<APIResponse<List<Employee>>> getAllEmployees(){
        List<Employee> employees= employeeService.getAllEmployees();

        APIResponse < List<Employee> >response = new APIResponse<>();
        response.setMessage("done");
        response.setData(employees);
        response.setStatus(200);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    //Read=http://localhost:8080/api/v1/employee/getbyid?id=1
    @GetMapping("/getById")
    public ResponseEntity<APIResponse<Employee>> getEmployeeBYId(
            @RequestParam long id

    ){
         Employee emp = employeeService.getEmployeeBYId(id);
        APIResponse <Employee > response = new APIResponse<>();
        response.setMessage("done");
        response.setData(emp);
        response.setStatus(200);
        return new ResponseEntity<>(response, HttpStatus.OK);

    }

}

