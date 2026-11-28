package com.ahmedmedhat.employee_management_system.service;

import com.ahmedmedhat.employee_management_system.dto.EmployeeRequest;
import com.ahmedmedhat.employee_management_system.dto.EmployeeResponse;
import com.ahmedmedhat.employee_management_system.entity.Employee;
import com.ahmedmedhat.employee_management_system.exception.DuplicateEmailException;
import com.ahmedmedhat.employee_management_system.exception.EmployeeNotFoundException;
import com.ahmedmedhat.employee_management_system.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<EmployeeResponse> findAll() {
        return employeeRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public EmployeeResponse findById(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException(
                        "Employee with id " + id + " not found"));
        return mapToResponse(employee);
    }

    @Override
    @Transactional
    public EmployeeResponse save(EmployeeRequest employeeRequest) {
        if (employeeRepository.existsByEmail(employeeRequest.getEmail())) {
            throw new DuplicateEmailException(
                    "Employee with email " + employeeRequest.getEmail() + " already exists");
        }

        Employee employee = new Employee();
        updateEmployeeFields(employee, employeeRequest);

        Employee savedEmployee = employeeRepository.save(employee);
        return mapToResponse(savedEmployee);
    }

    @Override
    @Transactional
    public EmployeeResponse update(Long id, EmployeeRequest employeeRequest) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException(
                        "Employee with id " + id + " not found"));

        if (employeeRepository.existsByEmailAndIdNot(employeeRequest.getEmail(), id)) {
            throw new DuplicateEmailException(
                    "Employee with email " + employeeRequest.getEmail() + " already exists");
        }

        updateEmployeeFields(employee, employeeRequest);

        return mapToResponse(employee);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException(
                        "Employee with id " + id + " not found"));

        employeeRepository.delete(employee);
    }

    private void updateEmployeeFields(Employee employee, EmployeeRequest request) {
        employee.setFirstName(request.getFirstName());
        employee.setLastName(request.getLastName());
        employee.setEmail(request.getEmail());
        employee.setSalary(request.getSalary());
        employee.setPhone(request.getPhone());
        employee.setDepartment(request.getDepartment());
        employee.setJoiningDate(request.getJoiningDate());
    }

    private EmployeeResponse mapToResponse(Employee employee) {
        return new EmployeeResponse(
                employee.getId(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getEmail(),
                employee.getSalary(),
                employee.getPhone(),
                employee.getDepartment(),
                employee.getJoiningDate()
        );
    }
}