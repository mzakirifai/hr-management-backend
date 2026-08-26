package co.id;

import co.id.dao.DepartmentDAO;
import co.id.dao.impl.DepartmentDAOImpl;

public class JavaBackendHr {

    public static void main(String[] args) {
        DepartmentDAO departmentDAO = new DepartmentDAOImpl();
        departmentDAO.getAllDepartments().forEach(System.out::println);
    }
}
