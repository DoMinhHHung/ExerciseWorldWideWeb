package iuh.fit.se.tuan08.service;

import iuh.fit.se.tuan08.entity.Employee;

import java.util.List;

public interface EmployeeService {
    void save(Employee employee);
    List<Employee> getAll();
    Employee getById(Long id);
    void deleteById(Long id);
}
