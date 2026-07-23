/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package co.id.service;

import co.id.model.Contract;
import co.id.model.Department;
import co.id.model.Employee;
import co.id.model.Position;
import java.util.List;

/**
 *
 * @author dzikr
 */
public interface MasterService {
    // Contract
    public List<Contract> getAllContracts();
    public List<Contract> getByContract(String keyword);
    public List<Contract> getContracts(int page, int size);
    public int countContracts();
    public Contract getByIdContract(int id);
    public void saveOrUpdateContract(Contract contract);
    public void deleteContract(int id);
    
    // Department
    public List<Department> getAllDepartments();
    public List<Department> getByDepartment(String keyword);
    public List<Department> getDepartments(int page, int size);
    public int countDepartments();
    public Department getByIdDepartment(int id);
    public void saveOrUpdateDepartment(Department department);
    public void deleteDepartment(int id);
    
    // Employee
    public List<Employee> getAllEmployees();
    public List<Employee> getByEmployee(String keyword);
    public List<Employee> getEmployees(int page, int size);
    public int countEmployees();
    public Employee getByIdEmployee(int id);
    public void saveOrUpdateEmployee(Employee employee);
    public void deleteEmployee(int id);
    
    // Position
    public List<Position> getAllPositions();
    public List<Position> getByPosition(String keyword);
    public List<Position> getPositions(int page, int size);
    public int countPositions();
    public Position getByIdPosition(int id);
    public void saveOrUpdatePosition(Position position);
    public void deletePosition(int id);
}
