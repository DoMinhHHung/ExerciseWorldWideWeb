package iuh.fit.se.tuan08.controller;

import iuh.fit.se.tuan08.entity.Employee;
import iuh.fit.se.tuan08.service.EmployeeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/employees")
public class EmployeeController {
    private final EmployeeService employeeService;

    // Explicit constructor to ensure injection without Lombok
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping({"", "/", "/list"})
    public String list(Model model) {
        List<Employee> employees = employeeService.getAll();
        model.addAttribute("employees", employees);
        return "employee-list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("employee", new Employee());
        model.addAttribute("formTitle", "REGISTRATION EMPLOYEE");
        model.addAttribute("submitLabel", "Register");
        return "employee-form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Employee employee) {
        employeeService.save(employee);
        return "redirect:/employees/list";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Employee emp = employeeService.getById(id);
        if (emp == null) {
            return "redirect:/employees/list";
        }
        model.addAttribute("employee", emp);
        model.addAttribute("formTitle", "UPDATE EMPLOYEE");
        model.addAttribute("submitLabel", "Register");
        return "employee-form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        employeeService.deleteById(id);
        return "redirect:/employees/list";
    }
}
