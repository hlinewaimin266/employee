package com.example.employee.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import com.example.employee.entities.Department;
import com.example.employee.entities.Employee;
import com.example.employee.repository.DepartmentRepository;
import com.example.employee.repository.EmployeeRepository;

@Controller
public class EmployeeController {

	public final EmployeeRepository employeeRepository;
	public final DepartmentRepository departmentRepository;
	
	public EmployeeController(EmployeeRepository employeeRepository,DepartmentRepository departmentRepository)
	{
		this.employeeRepository=employeeRepository;
		this.departmentRepository=departmentRepository;
	}
	
	
	@GetMapping("/add")
	public String addshowform(Model model) {

	    System.out.println("ADD FORM METHOD CALLED");

	    List<Department> departments = departmentRepository.getAllDepartments();

	    System.out.println("Departments count: " + departments.size());

	    model.addAttribute("employee", new Employee());
	    model.addAttribute("departments", departments);

	    return "add";
	}
	
	// data add from form to bd table
	@PostMapping("/add")
	public String addEmployee(@ModelAttribute ("employee") Employee  employee){
		
		employeeRepository.add(employee);
		return "redirect:/add";
		
	}
	
	//display all employee list
	@GetMapping("/list")
	public String dispalyEmployeeList(Model model) {
		List<Employee> employees = employeeRepository.getAllemployee();
		model.addAttribute("employees",employees);
		return "list";
	}
	

	// display Update form
	@GetMapping("/edit/{id}")
	public String ShowupdateForm(@PathVariable int id, Model model) {

	    List<Department> departments = departmentRepository.getAllDepartments();
	    Employee employee = employeeRepository.getById(id);
	    model.addAttribute("employee", employee);
	    model.addAttribute("departments", departments);

	    return "edit";
	}
	

	@PostMapping("/edit")
	public String updateEmployee(@ModelAttribute("employee") Employee employee) {
	    int result = employeeRepository.updateEmployee(employee);
	    return "redirect:/list";
	}
	

	// Display Delete Confirmation Form
	@GetMapping("/delete/{id}")
	public String showDeleteForm(@PathVariable("id") int id,Model model) {

	    Employee employee = employeeRepository.getById(id);
	    model.addAttribute("employee", employee);

	    return "delete";
	}


	// Delete Employee
	@PostMapping("/delete/{id}")
	public String deleteEmployee(@PathVariable("id") int id) {

	    employeeRepository.deleteEmployee(id);
	    return "redirect:/list";
	}

}
