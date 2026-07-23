package co.id.service.impl;

import co.id.dao.ContractDAO;
import co.id.dao.DepartmentDAO;
import co.id.dao.EmployeeDAO;
import co.id.dao.PositionDAO;
import co.id.dao.impl.ContractDAOImpl;
import co.id.dao.impl.DepartmentDAOImpl;
import co.id.dao.impl.EmployeeDAOImpl;
import co.id.dao.impl.PositionDAOImpl;
import co.id.model.Contract;
import co.id.model.Department;
import co.id.model.Employee;
import co.id.model.Position;
import co.id.service.MasterService;
import java.util.List;


public class MasterServiceImpl implements MasterService{
    private final ContractDAO contractDAO;
    private final DepartmentDAO departmentDAO;
    private final EmployeeDAO employeeDAO;
    private final PositionDAO positionDAO;

    public MasterServiceImpl() {
        contractDAO = new ContractDAOImpl();
        departmentDAO = new DepartmentDAOImpl();
        employeeDAO = new EmployeeDAOImpl();
        positionDAO = new PositionDAOImpl();
    }

    // Contract
    @Override
    public List<Contract> getAllContracts() {
        return contractDAO.getAllContracts();
    }

    @Override
    public List<Contract> getByContract(String keyword) {
        return contractDAO.getBy(keyword);
    }

    @Override
    public List<Contract> getContracts(int page, int size) {
        return contractDAO.getContracts(page, size);
    }

    @Override
    public int countContracts() {
        return contractDAO.countContracts();
    }

    @Override
    public Contract getByIdContract(int id) {
        return contractDAO.getById(id);
    }

    @Override
    public void saveOrUpdateContract(Contract contract) {
        contractDAO.saveOrUpdate(contract);
    }

    @Override
    public void deleteContract(int id) {
        contractDAO.delete(id);
    }

    // Department
    @Override
    public List<Department> getAllDepartments() {
        return departmentDAO.getAllDepartments();
    }

    @Override
    public List<Department> getByDepartment(String keyword) {
        return departmentDAO.getBy(keyword);
    }

    @Override
    public List<Department> getDepartments(int page, int size) {
        return departmentDAO.getDepartments(page, size);
    }

    @Override
    public int countDepartments() {
        return departmentDAO.countDepartments();
    }

    @Override
    public Department getByIdDepartment(int id) {
        return departmentDAO.getById(id);
    }

    @Override
    public void saveOrUpdateDepartment(Department department) {
        departmentDAO.saveOrUpdate(department);
    }

    @Override
    public void deleteDepartment(int id) {
        departmentDAO.delete(id);
    }

    // Employee
    @Override
    public List<Employee> getAllEmployees() {
        return employeeDAO.getAllEmployees();
    }

    @Override
    public List<Employee> getByEmployee(String keyword) {
        return employeeDAO.getBy(keyword);
    }

    @Override
    public List<Employee> getEmployees(int page, int size) {
        return employeeDAO.getEmployees(page, size);
    }

    @Override
    public int countEmployees() {
        return employeeDAO.countEmployees();
    }

    @Override
    public Employee getByIdEmployee(int id) {
        return employeeDAO.getById(id);
    }

    @Override
    public void saveOrUpdateEmployee(Employee employee) {
        employeeDAO.saveOrUpdate(employee);
    }

    @Override
    public void deleteEmployee(int id) {
        employeeDAO.delete(id);
    }

    // Position
    @Override
    public List<Position> getAllPositions() {
        return positionDAO.getAllPositions();
    }

    @Override
    public List<Position> getByPosition(String keyword) {
        return positionDAO.getBy(keyword);
    }

    @Override
    public List<Position> getPositions(int page, int size) {
        return positionDAO.getPositions(page, size);
    }

    @Override
    public int countPositions() {
        return positionDAO.countPositions();
    }

    @Override
    public Position getByIdPosition(int id) {
        return positionDAO.getById(id);
    }

    @Override
    public void saveOrUpdatePosition(Position position) {
        positionDAO.saveOrUpdate(position);
    }

    @Override
    public void deletePosition(int id) {
        positionDAO.delete(id);
    }
}
