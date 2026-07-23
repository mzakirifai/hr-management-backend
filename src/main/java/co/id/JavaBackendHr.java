/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package co.id;

import co.id.dao.DepartmentDAO;
import co.id.dao.impl.DepartmentDAOImpl;

/**
 *
 * @author dzikr
 */
public class JavaBackendHr {

    public static void main(String[] args) {
        DepartmentDAO departmentDAO = new DepartmentDAOImpl();
        departmentDAO.getAllDepartments().forEach(System.out::println);
    }
}
