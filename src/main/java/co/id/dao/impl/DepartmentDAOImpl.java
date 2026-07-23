package co.id.dao.impl;

import co.id.config.DatabaseConfiguration;
import co.id.dao.DepartmentDAO;
import co.id.model.Department;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DepartmentDAOImpl extends DatabaseConfiguration implements DepartmentDAO{

    @Override
    public List<Department> getAllDepartments() {
        List<Department> departments = new ArrayList<>();
        String sql = "SELECT * FROM mst_department";

        try(Connection connection = getConnection();
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql)){

            while(resultSet.next()){
                departments.add(mapResultSetToDepartment(resultSet));
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }

        return departments;
    }

    @Override
    public List<Department> getBy(String keyword) {
        List<Department> departments = new ArrayList<>();
        String sql = "SELECT * FROM mst_department WHERE department_name LIKE ?";

        try(Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){

            preparedStatement.setString(1, "%" + keyword + "%");

            try (ResultSet resultSet = preparedStatement.executeQuery()){
                while(resultSet.next()){
                    departments.add(mapResultSetToDepartment(resultSet));
                }
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }

        return departments;
    }

    @Override
    public List<Department> getDepartments(int page, int size) {
        List<Department> departments = new ArrayList<>();
        String sql = "SELECT * FROM mst_department ORDER BY department_id LIMIT ? OFFSET ?";

        try(Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){

            preparedStatement.setInt(1, size);
            preparedStatement.setInt(2, (page - 1) * size);

            try(ResultSet resultSet = preparedStatement.executeQuery()){
                while(resultSet.next()){
                    departments.add(mapResultSetToDepartment(resultSet));
                }
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }

        return departments;
    }

    @Override
    public int countDepartments() {
        String sql = "SELECT COUNT(*) AS total FROM mst_department";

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
    public Department getById(int id) {
        String sql = "SELECT * FROM mst_department WHERE department_id = ?";

        try(Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){

            preparedStatement.setInt(1, id);

            try(ResultSet resultSet = preparedStatement.executeQuery()){
                if(resultSet.next()){
                    return mapResultSetToDepartment(resultSet);
                }
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }

        return null;
    }

    @Override
    public void saveOrUpdate(Department department) {
        String sqlInsert = "INSERT INTO mst_department(department_name, created_date, updated_date, created_by) VALUES (?, ?, ?, ?)";
        String sqlUpdate = "UPDATE mst_department SET department_name = ?, updated_date = ? WHERE department_id = ?";

        try (Connection connection = getConnection()){
            if (department.getId() == 0){
                try (PreparedStatement preparedStatement = connection.prepareStatement(sqlInsert)){
                    preparedStatement.setString(1, department.getName());
                    preparedStatement.setObject(2, department.getCreated_date());
                    preparedStatement.setObject(3, null);
                    preparedStatement.setString(4, department.getCreated_by());
                    
                    preparedStatement.executeUpdate();
                }
            }else{
                try(PreparedStatement preparedStatement = connection.prepareStatement(sqlUpdate)){
                    preparedStatement.setString(1, department.getName());
                    preparedStatement.setObject(2, department.getUpdated_date());
                    preparedStatement.setInt(3, department.getId());
                    
                    preparedStatement.executeUpdate();
                }
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM mst_department WHERE department_id = ?";

        try(Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){
            preparedStatement.setInt(1, id);
            
            preparedStatement.executeUpdate();
        }catch(Exception exception){
            exception.printStackTrace();
        }
    }

    // Helper method untuk mapping ResultSet ke object Department
    private Department mapResultSetToDepartment(ResultSet resultSet) throws Exception{
        Department department = new Department();
        department.setId(resultSet.getInt("department_id"));
        department.setName(resultSet.getString("department_name"));

        String createdDate = resultSet.getString("created_date");
        if(createdDate != null) 
            department.setCreated_date(LocalDate.parse(createdDate));

        String updatedDate = resultSet.getString("updated_date");
        if(updatedDate != null) 
            department.setUpdated_date(LocalDate.parse(updatedDate));

        department.setCreated_by(resultSet.getString("created_by"));
        
        return department;
    }
}