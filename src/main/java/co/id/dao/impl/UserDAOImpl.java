package co.id.dao.impl;

import co.id.config.DatabaseConfiguration;
import co.id.dao.UserDAO;
import co.id.model.Employee;
import co.id.model.Payroll;
import co.id.model.User;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class UserDAOImpl extends DatabaseConfiguration implements UserDAO{

    @Override
    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM users";

        try(Connection connection = getConnection();
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql)){

            while(resultSet.next()){
                users.add(mapResultSetToUser(resultSet));
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }

        return users;
    }

    @Override
    public List<User> getUsers(int page, int size) {
        List<User> users = new ArrayList<>();
        String sql = "SELECT u.*, e.employee_name " +
            "FROM users u " +
            "LEFT JOIN mst_employee e ON u.employee_id = e.employee_id " +
            "ORDER BY u.user_id LIMIT ? OFFSET ?";
        
        try(Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){

            preparedStatement.setInt(1, size);
            preparedStatement.setInt(2, (page - 1) * size);

            try(ResultSet resultSet = preparedStatement.executeQuery()){
                while(resultSet.next()){
                    users.add(mapResultSetToUser(resultSet));
                }
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }

        return users;
    }

    @Override
    public int countUsers() {
        String sql = "SELECT COUNT(*) AS total FROM users";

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
    public User getById(int id) {
        String sql = "SELECT * FROM users WHERE user_id = ?";

        try(Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){

            preparedStatement.setInt(1, id);

            try(ResultSet resultSet = preparedStatement.executeQuery()){
                if(resultSet.next()){
                    return mapResultSetToUser(resultSet);
                }
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }

        return null;
    }

    @Override
    public User getByUsername(String username) {
        String sql = "SELECT u.*, e.employee_name " +
            "FROM users u " +
            "LEFT JOIN mst_employee e ON u.employee_id = e.employee_id " +
            "WHERE u.username = ?";

        try(Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){

            preparedStatement.setString(1, username);

            try(ResultSet resultSet = preparedStatement.executeQuery()){
                if(resultSet.next()){
                    return mapResultSetToUser(resultSet);
                }
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }

        return null;
    }
    
    @Override
    public List<User> getByKeyword(String keyword) {
        List<User> users = new ArrayList<>();
        String sql = "SELECT u.*, e.employee_name " +
            "FROM users u " +
            "LEFT JOIN mst_employee e ON u.employee_id = e.employee_id " +
            "WHERE u.username LIKE ? OR u.full_name LIKE ?";

        try(Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){

            preparedStatement.setString(1, "%" + keyword + "%");
            preparedStatement.setString(2, "%" + keyword + "%");

            try (ResultSet resultSet = preparedStatement.executeQuery()){
                while(resultSet.next()){
                    users.add(mapResultSetToUser(resultSet));
                }
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }

        return users;
    }

    @Override
    public void saveOrUpdate(User user) {
        String sqlInsert = "INSERT INTO users(username, password, full_name, role, employee_id, photo_path, created_date) VALUES (?, ?, ?, ?, ?, ?, ?)";
        String sqlUpdate = "UPDATE users SET full_name = ?, role = ?, employee_id = ?, photo_path = ?, updated_date = ? WHERE user_id = ?";

        try (Connection connection = getConnection()){
            if (user.getId() == 0){
                try (PreparedStatement preparedStatement = connection.prepareStatement(sqlInsert)){
                    preparedStatement.setString(1, user.getUsername());
                    preparedStatement.setString(2, user.getPassword());
                    preparedStatement.setString(3, user.getFullName());
                    preparedStatement.setString(4, user.getRole());
                    
                    if (user.getEmployee() != null) {
                        preparedStatement.setInt(5, user.getEmployee().getId());
                    } else {
                        preparedStatement.setNull(5, java.sql.Types.INTEGER);
                    }
                    
                    preparedStatement.setString(6, user.getPhotoPath());
                    preparedStatement.setObject(7, user.getCreated_date());
                    
                    preparedStatement.executeUpdate();
                }
            }else{
                try(PreparedStatement preparedStatement = connection.prepareStatement(sqlUpdate)){
                    preparedStatement.setString(1, user.getFullName());
                    preparedStatement.setString(2, user.getRole());
                    
                    if (user.getEmployee() != null) {
                        preparedStatement.setInt(3, user.getEmployee().getId());
                    } else {
                        preparedStatement.setNull(3, java.sql.Types.INTEGER);
                    }
                    
                    preparedStatement.setString(4, user.getPhotoPath());
                    preparedStatement.setObject(5, user.getUpdated_date());
                    preparedStatement.setInt(6, user.getId());
                    
                    preparedStatement.executeUpdate();
                }
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }
    }

    @Override
    public void updatePassword(int id, String hashedPassword) {
        String sql = "UPDATE users SET password = ?, updated_date = ? WHERE user_id = ?";
        
        try(Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){
            
            preparedStatement.setString(1, hashedPassword);
            preparedStatement.setObject(2, LocalDate.now());
            preparedStatement.setInt(3, id);
            
            preparedStatement.executeUpdate();
        }catch(Exception exception){
            exception.printStackTrace();
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM users WHERE user_id = ?";

        try(Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){
            preparedStatement.setInt(1, id);
            
            preparedStatement.executeUpdate();
        }catch(Exception exception){
            exception.printStackTrace();
        }
    }
    
    // Helper method untuk mapping ResultSet ke object User
    private User mapBasicResultSetToUser(ResultSet resultSet) throws Exception{
        User user = new User();
        user.setId(resultSet.getInt("user_id"));
        user.setUsername(resultSet.getString("username"));
        user.setPassword(resultSet.getString("password"));
        user.setFullName(resultSet.getString("full_name"));
        user.setRole(resultSet.getString("role"));
        user.setPhotoPath(resultSet.getString("photo_path"));

        String createdDate = resultSet.getString("created_date");
        if(createdDate != null) 
            user.setCreated_date(LocalDate.parse(createdDate));

        String updatedDate = resultSet.getString("updated_date");
        if(updatedDate != null) 
            user.setUpdated_date(LocalDate.parse(updatedDate));
        
        int employeeId = resultSet.getInt("employee_id");
        if(!resultSet.wasNull()){
            Employee employee = new Employee();
            employee.setId(employeeId);
            user.setEmployee(employee);
        }
        
        return user;
    }
    
    // Helper method untuk mapping ResultSet ke object User
    private User mapResultSetToUser(ResultSet resultSet) throws Exception{
        User user = mapBasicResultSetToUser(resultSet);
        
        if (user.getEmployee() != null) {
            try {
                String employeeName = resultSet.getString("employee_name");
                user.getEmployee().setName(employeeName);
            } catch (Exception ignored) {
                // Kolom employee_name tidak ada di query ini
            }
        }
        
        return user;
    }
}
