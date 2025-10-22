package iuh.fit.se.bai1.Bai1.dao;

import iuh.fit.se.bai1.Bai1.entity.Employee;

import java.util.List;

public interface EmployeeDAO {
    void save(Employee employee);
    void update(Employee employee);
    void deleteById(int id);
    Employee getById(int id);
    List<Employee> getAll();
    Employee getByIdDirectMapper(int id);
}