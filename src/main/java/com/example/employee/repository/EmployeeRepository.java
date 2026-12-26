package com.example.employee.repository;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.example.employee.entities.Employee;

@Repository
public class EmployeeRepository {

	private final JdbcTemplate jdbcTemplate;

	public EmployeeRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;

	}

	public int add(Employee employee) {
		String sql = "insert into employee(name,dob,position,department_id) values(?,?,?,?)";

		return jdbcTemplate.update(sql, employee.getName(), employee.getDob(), employee.getPosition(),
				employee.getDepartment_id());
	}

	public List<Employee> getAllemployee() {
		String sql = "select e.id,e.name,e.dob,e.position,e.department_id,d.name as department"
				+ " from employee e left join department d on e.department_id = d.id";

		return jdbcTemplate.query(sql, (rs, romNum) -> {

			Employee emp = new Employee();
			emp.setId(rs.getInt("id"));
			emp.setName(rs.getString("name"));
			emp.setDob(rs.getString("dob"));
			emp.setPosition(rs.getString("position"));
//			emp.setDepartment_id(rs.getInt("department_id"));
			emp.setDepartment_id((Integer) rs.getObject("department_id"));
			emp.setDepartment(rs.getString("department"));

			return emp;
		});

	}

	public Employee getById(int id) {
		String sql = "SELECT e.id, e.name, e.dob, e.position, e.department_id, d.name AS department "
				+ "FROM employee e " + "LEFT JOIN department d ON e.department_id = d.id " + "WHERE e.id = ?";

		return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {
			Employee emp = new Employee();
			emp.setId(rs.getInt("id"));
			emp.setName(rs.getString("name"));
			emp.setDob(rs.getString("dob"));
			emp.setPosition(rs.getString("position"));
			emp.setDepartment_id(rs.getInt("department_id"));
			emp.setDepartment(rs.getString("department"));
			return emp;
		}, id);
	}

	public int updateEmployee(Employee employee) {
		String sql = "UPDATE employee SET name = ?, dob = ?, position = ?, department_id = ? WHERE id = ?";

		return jdbcTemplate.update(sql, employee.getName(), employee.getDob(), employee.getPosition(),
				employee.getDepartment_id(), // or getDepartmentId()
				employee.getId());
	}

	public int deleteEmployee(int id) {
		String sql = "DELETE FROM employee WHERE id = ?";

		return jdbcTemplate.update(sql, id);
	}

}
