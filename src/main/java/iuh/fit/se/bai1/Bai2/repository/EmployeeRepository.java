package iuh.fit.se.bai1.Bai2.repository;

import iuh.fit.se.bai1.Bai2.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    List<Employee> findByRole(String role);
    List<Employee> findByNameContaining(String keyword);
}