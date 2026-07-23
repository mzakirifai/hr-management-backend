package co.id.dao.impl;

import co.id.config.DatabaseConfiguration;
import co.id.dao.EmployeeDAO;
import co.id.model.Contract;
import co.id.model.Department;
import co.id.model.Employee;
import co.id.model.Position;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAOImpl extends DatabaseConfiguration implements EmployeeDAO{

    @Override
    public List<Employee> getAllEmployees() {
        List<Employee> employees = new ArrayList<>();
        String sql = "SELECT * FROM mst_employee";

        try(Connection connection = getConnection();
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql)){

            while(resultSet.next()){
                employees.add(mapBasicResultSetToEmployee(resultSet));
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }

        return employees;
    }

    @Override
    public List<Employee> getBy(String keyword) {
        List<Employee> employees = new ArrayList<>();
        // String sql = "SELECT * FROM mst_employee WHERE employee_code LIKE ?";
        String sql = "SELECT e.*, "
                + "e.department_id, "
                + "d.department_name, "
                + "e.position_id, "
                + "p.position_name, "
                + "e.contract_id, "
                + "c.contract_type "
                + "FROM mst_employee e "
                + "LEFT JOIN mst_department d ON e.department_id = d.department_id "
                + "LEFT JOIN mst_position p ON e.position_id = p.position_id "
                + "LEFT JOIN mst_contract c ON e.contract_id = c.contract_id "
                + "WHERE employee_name LIKE ? OR employee_code LIKE ?";
        
        try(Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){

            preparedStatement.setString(1, "%" + keyword + "%");

            try (ResultSet resultSet = preparedStatement.executeQuery()){
                while(resultSet.next()){
                    employees.add(mapResultSetToEmployee(resultSet));
                }
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }

        return employees;
    }

    @Override
    public List<Employee> getEmployees(int page, int size) {
        List<Employee> employees = new ArrayList<>();
        // String sql = "SELECT * FROM mst_employee ORDER BY employee_id LIMIT ? OFFSET ?";
        String sql = "SELECT e.*, "
                + "e.department_id, "
                + "d.department_name, "
                + "e.position_id, "
                + "p.position_name, "
                + "e.contract_id, "
                + "c.contract_type "
                + "FROM mst_employee e "
                + "LEFT JOIN mst_department d ON e.department_id = d.department_id "
                + "LEFT JOIN mst_position p ON e.position_id = p.position_id "
                + "LEFT JOIN mst_contract c ON e.contract_id = c.contract_id "
                + "ORDER BY e.employee_id "
                + "LIMIT ? OFFSET ?";
        
        try(Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){

            preparedStatement.setInt(1, size);
            preparedStatement.setInt(2, (page - 1) * size);

            try(ResultSet resultSet = preparedStatement.executeQuery()){
                while(resultSet.next()){
                    employees.add(mapResultSetToEmployee(resultSet));
                }
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }

        return employees;
    }

    @Override
    public int countEmployees() {
        String sql = "SELECT COUNT(*) AS total FROM mst_employee";

        try(Connection connection = getConnection();
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql)){

            if(resultSet.next()){
                return resultSet.getInt("total");
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }

        return 0;
    }

    @Override
    public Employee getById(int id) {
        String sql = "SELECT * FROM mst_employee WHERE employee_id = ?";

        try(Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){

            preparedStatement.setInt(1, id);

            try(ResultSet resultSet = preparedStatement.executeQuery()){
                if(resultSet.next()){
                    return mapResultSetToEmployee(resultSet);
                }
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }

        return null;
    }

    @Override
    public void saveOrUpdate(Employee employee) {
        String sqlInsert = "INSERT INTO mst_employee(employee_code, employee_name, address, phone, email, gender, hire_date, status, start_date, end_date, contract_id, department_id, position_id, created_date, updated_date, created_by) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        String sqlUpdate = "UPDATE mst_employee SET employee_code = ?, employee_name = ?, address = ?, phone = ?, email = ?, gender = ?, hire_date = ?, status = ?, start_date = ?, end_date = ?, contract_id = ?, department_id = ?, position_id = ?, updated_date = ? WHERE employee_id = ?";

        try (Connection connection = getConnection()){
            if (employee.getId() == 0){
                try (PreparedStatement preparedStatement = connection.prepareStatement(sqlInsert)){
                    preparedStatement.setString(1, employee.getCode());
                    preparedStatement.setString(2, employee.getName());
                    preparedStatement.setString(3, employee.getAddress());
                    preparedStatement.setString(4, employee.getPhone());
                    preparedStatement.setString(5, employee.getEmail());
                    preparedStatement.setString(6, employee.getGender());
                    preparedStatement.setObject(7, employee.getHireDate());
                    preparedStatement.setString(8, employee.getStatus());
                    preparedStatement.setObject(9, employee.getStartDate());
                    preparedStatement.setObject(10, employee.getEndDate());
                    
                    if(employee.getContract() != null){
                        preparedStatement.setInt(11, employee.getContract().getId());
                    } else {
                        preparedStatement.setNull(11, java.sql.Types.INTEGER);
                    }

                    if(employee.getDepartment() != null){
                        preparedStatement.setInt(12, employee.getDepartment().getId());
                    } else {
                        preparedStatement.setNull(12, java.sql.Types.INTEGER);
                    }

                    if(employee.getPosition() != null){
                        preparedStatement.setInt(13, employee.getPosition().getId());
                    } else {
                        preparedStatement.setNull(13, java.sql.Types.INTEGER);
                    }
                    
                    preparedStatement.setObject(14, employee.getCreated_date());
                    preparedStatement.setObject(15, null);
                    preparedStatement.setString(16, employee.getCreated_by());
                    
                    preparedStatement.executeUpdate();
                }
            }else{
                try(PreparedStatement preparedStatement = connection.prepareStatement(sqlUpdate)){
                    preparedStatement.setString(1, employee.getCode());
                    preparedStatement.setString(2, employee.getName());
                    preparedStatement.setString(3, employee.getAddress());
                    preparedStatement.setString(4, employee.getPhone());
                    preparedStatement.setString(5, employee.getEmail());
                    preparedStatement.setString(6, employee.getGender());
                    preparedStatement.setObject(7, employee.getHireDate());
                    preparedStatement.setString(8, employee.getStatus());
                    preparedStatement.setObject(9, employee.getStartDate());
                    preparedStatement.setObject(10, employee.getEndDate());
                    
                    if(employee.getContract() != null){
                        preparedStatement.setInt(11, employee.getContract().getId());
                    } else {
                        preparedStatement.setNull(11, java.sql.Types.INTEGER);
                    }

                    if(employee.getDepartment() != null){
                        preparedStatement.setInt(12, employee.getDepartment().getId());
                    } else {
                        preparedStatement.setNull(12, java.sql.Types.INTEGER);
                    }

                    if(employee.getPosition() != null){
                        preparedStatement.setInt(13, employee.getPosition().getId());
                    } else {
                        preparedStatement.setNull(13, java.sql.Types.INTEGER);
                    }
                    
                    preparedStatement.setObject(14, employee.getUpdated_date());
                    preparedStatement.setInt(15, employee.getId());
                    
                    preparedStatement.executeUpdate();
                }
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM mst_employee WHERE employee_id = ?";

        try(Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){
            preparedStatement.setInt(1, id);
            
            preparedStatement.executeUpdate();
        }catch(Exception exception){
            exception.printStackTrace();
        }
    }
    
    // Helper method untuk mapping ResultSet ke object Employee
    private Employee mapBasicResultSetToEmployee(ResultSet resultSet) throws Exception{
        Employee employee = new Employee();
        employee.setId(resultSet.getInt("employee_id"));
        employee.setCode(resultSet.getString("employee_code"));
        employee.setName(resultSet.getString("employee_name"));
        employee.setAddress(resultSet.getString("address"));
        employee.setPhone(resultSet.getString("phone"));
        employee.setEmail(resultSet.getString("email"));
        employee.setGender(resultSet.getString("gender"));
        
        String hireDate = resultSet.getString("hire_date");
        if(hireDate != null) 
            employee.setHireDate(LocalDate.parse(hireDate));
        
        employee.setStatus(resultSet.getString("status"));
        
        String startDate = resultSet.getString("start_date");
        if(startDate != null) 
            employee.setStartDate(LocalDate.parse(startDate));
        
        String endDate = resultSet.getString("end_date");
        if(endDate != null) 
            employee.setEndDate(LocalDate.parse(endDate));
        
        String createdDate = resultSet.getString("created_date");
        if(createdDate != null) 
            employee.setCreated_date(LocalDate.parse(createdDate));

        String updatedDate = resultSet.getString("updated_date");
        if(updatedDate != null) 
            employee.setUpdated_date(LocalDate.parse(updatedDate));

        employee.setCreated_by(resultSet.getString("created_by"));
        
        return employee;
    }
    
    // Helper method untuk mapping ResultSet ke object Employee
    private Employee mapResultSetToEmployee(ResultSet resultSet) throws Exception{
        Employee employee = new Employee();
        employee.setId(resultSet.getInt("employee_id"));
        employee.setCode(resultSet.getString("employee_code"));
        employee.setName(resultSet.getString("employee_name"));
        employee.setAddress(resultSet.getString("address"));
        employee.setPhone(resultSet.getString("phone"));
        employee.setEmail(resultSet.getString("email"));
        employee.setGender(resultSet.getString("gender"));
        
        String hireDate = resultSet.getString("hire_date");
        if(hireDate != null) 
            employee.setHireDate(LocalDate.parse(hireDate));
        
        employee.setStatus(resultSet.getString("status"));
        
        String startDate = resultSet.getString("start_date");
        if(startDate != null) 
            employee.setStartDate(LocalDate.parse(startDate));
        
        String endDate = resultSet.getString("end_date");
        if(endDate != null) 
            employee.setEndDate(LocalDate.parse(endDate));
        
        String createdDate = resultSet.getString("created_date");
        if(createdDate != null) 
            employee.setCreated_date(LocalDate.parse(createdDate));

        String updatedDate = resultSet.getString("updated_date");
        if(updatedDate != null) 
            employee.setUpdated_date(LocalDate.parse(updatedDate));

        employee.setCreated_by(resultSet.getString("created_by"));
        
        int contractId = resultSet.getInt("contract_id");
        if(!resultSet.wasNull()){
            Contract c = new Contract();
            c.setId(contractId);
            c.setType(resultSet.getString("contract_type"));
            employee.setContract(c);
        }

        int positionId = resultSet.getInt("position_id");
        if(!resultSet.wasNull()){
            Position p = new Position();
            p.setId(positionId);
            p.setName(resultSet.getString("position_name"));
            employee.setPosition(p);
        }

        int deptId = resultSet.getInt("department_id");
        if(!resultSet.wasNull()){
            Department d = new Department();
            d.setId(deptId);
            d.setName(resultSet.getString("department_name"));
            employee.setDepartment(d);          
        }
        
        return employee;
    }
}
