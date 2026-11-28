package com.ahmedmedhat.employee_management_system.service;

import com.ahmedmedhat.employee_management_system.dto.EmployeeRequest;
import com.ahmedmedhat.employee_management_system.dto.EmployeeResponse;

import java.util.List;

public interface EmployeeService {

    List<EmployeeResponse> findAll();

    EmployeeResponse findById(Long id);

    EmployeeResponse save(EmployeeRequest  employeeRequest);

    EmployeeResponse update(Long id,EmployeeRequest employeeRequest);

    void deleteById(Long id);
}
