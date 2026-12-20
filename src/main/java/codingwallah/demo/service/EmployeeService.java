package codingwallah.demo.service;

import java.util.List;

import codingwallah.demo.model.Employee;

public interface EmployeeService {

  Employee createEmployee(Employee employee);

  List<Employee> readEmployees();

  Employee updateEmployee(long id, Employee employee);

  boolean deleteEmployee(long id);

  Employee getEmployeeById(long id);
}
