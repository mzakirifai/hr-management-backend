package co.id.dao;

import co.id.model.Department;
import java.util.List;

public interface DepartmentDAO {
    public List<Department> getAllDepartments();
    public List<Department> getBy(String keyword);
    public List<Department> getDepartments(int page, int size);
    public int countDepartments();
    public Department getById(int id);
    public void saveOrUpdate(Department department);
    public void delete(int id);
}
