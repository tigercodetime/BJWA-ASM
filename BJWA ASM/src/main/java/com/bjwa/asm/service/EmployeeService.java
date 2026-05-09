package com.bjwa.asm.service;

import com.bjwa.asm.model.Employee;
import com.bjwa.asm.model.EmployeeUpdateRequest;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class EmployeeService {

    /** Key = Employee ID, Value = Employee (theo đề bài). */
    private final Map<String, Employee> employees = new ConcurrentHashMap<>();

    public Collection<Employee> findAll() {
        return employees.values();
    }

    public Optional<Employee> findById(String employeeId) {
        return Optional.ofNullable(employees.get(employeeId));
    }

    public boolean save(Employee employee) {
        String id = employee.getEmployeeId();
        if (employees.containsKey(id)) {
            return false;
        }
        employees.put(id, employee);
        return true;
    }

    public Optional<Employee> update(String employeeId, EmployeeUpdateRequest request) {
        Employee existing = employees.get(employeeId);
        if (existing == null) {
            return Optional.empty();
        }
        existing.setEmployeeName(request.getEmployeeName());
        existing.setEmployeeEmail(request.getEmployeeEmail());
        existing.setLocation(request.getLocation());
        return Optional.of(existing);
    }

    public boolean delete(String employeeId) {
        return employees.remove(employeeId) != null;
    }
}
