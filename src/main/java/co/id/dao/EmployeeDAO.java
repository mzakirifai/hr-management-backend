package co.id.dao;

import co.id.model.Employee;
import java.util.List;

public interface EmployeeDAO {
    public List<Employee> getAllEmployees();
    public List<Employee> getBy(String keyword);
    public List<Employee> getEmployees(int page, int size);
    public int countEmployees();
    public Employee getById(int id);
    public void saveOrUpdate(Employee employee);
    public void delete(int id);
}
