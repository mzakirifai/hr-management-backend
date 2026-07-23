package co.id.dao.impl;

import co.id.config.DatabaseConfiguration;
import co.id.dao.PerformanceDAO;
import co.id.model.Employee;
import co.id.model.Performance;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PerformanceDAOImpl extends DatabaseConfiguration implements PerformanceDAO{

    @Override
    public List<Performance> getAllPerformances() {
        List<Performance> performances = new ArrayList<>();
        String sql = "SELECT * FROM trx_performance";

        try(Connection connection = getConnection();
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql)){

            while(resultSet.next()){
                performances.add(mapResultSetToPerformance(resultSet));
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }

        return performances;
    }

    @Override
    public List<Performance> getPerformanceByEmployee(String employeeName) {
        List<Performance> performances = new ArrayList<>();
        // String sql = "SELECT * FROM trx_performance WHERE employee_id = ?";
        String sql = "SELECT perf.*, e.employee_name " +
                     "FROM trx_performance perf " +
                     "JOIN mst_employee e ON perf.employee_id = e.employee_id " +
                     "WHERE e.employee_name LIKE ?";

        try(Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){

            preparedStatement.setString(1, "%" + employeeName + "%");

            try (ResultSet resultSet = preparedStatement.executeQuery()){
                while(resultSet.next()){
                    performances.add(mapResultSetToPerformance(resultSet));
                }
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }

        return performances;
    }

    @Override
    public List<Performance> getPerformances(int page, int size) {
        List<Performance> performances = new ArrayList<>();
        // String sql = "SELECT * FROM trx_performance ORDER BY performance_id LIMIT ? OFFSET ?";
        String sql = "SELECT perf.*, e.employee_name " +
            "FROM trx_performance perf " +
            "JOIN mst_employee e ON perf.employee_id = e.employee_id " +
            "ORDER BY perf.performance_id LIMIT ? OFFSET ?";
        
        try(Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){

            preparedStatement.setInt(1, size);
            preparedStatement.setInt(2, (page - 1) * size);

            try(ResultSet resultSet = preparedStatement.executeQuery()){
                while(resultSet.next()){
                    performances.add(mapResultSetToPerformance(resultSet));
                }
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }

        return performances;
    }

    @Override
    public int countPerformances() {
        String sql = "SELECT COUNT(*) AS total FROM trx_performance";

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
    public Performance getById(int id) {
        String sql = "SELECT * FROM trx_performance WHERE performance_id = ?";

        try(Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){

            preparedStatement.setInt(1, id);

            try(ResultSet resultSet = preparedStatement.executeQuery()){
                if(resultSet.next()){
                    return mapResultSetToPerformance(resultSet);
                }
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }

        return null;
    }

    @Override
    public void saveOrUpdate(Performance performance) {
        String sqlInsert = "INSERT INTO trx_performance(period, score, remark, employee_id, createddate, createdby) VALUES (?, ?, ?, ?, ?, ?)";
        String sqlUpdate = "UPDATE trx_performance SET period = ?, updateddate = ? WHERE performance_id = ?";

        try (Connection connection = getConnection()){
            if (performance.getId() == 0){
                try (PreparedStatement preparedStatement = connection.prepareStatement(sqlInsert)){
                    preparedStatement.setString(1, performance.getPeriod());
                    preparedStatement.setLong(2, performance.getScore());
                    preparedStatement.setString(3, performance.getRemark());
                    preparedStatement.setInt(4, performance.getEmployee().getId());
                    preparedStatement.setObject(5, performance.getCreated_date());
                    preparedStatement.setString(6, performance.getCreated_by());
                    
                    preparedStatement.executeUpdate();
                }
            }else{
                try(PreparedStatement preparedStatement = connection.prepareStatement(sqlUpdate)){
                    preparedStatement.setString(1, performance.getPeriod());
                    preparedStatement.setObject(2, performance.getUpdated_date());
                    preparedStatement.setInt(3, performance.getId());
                    
                    preparedStatement.executeUpdate();
                }
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM trx_performance WHERE performance_id = ?";

        try(Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){
            preparedStatement.setInt(1, id);
            
            preparedStatement.executeUpdate();
        }catch(Exception exception){
            exception.printStackTrace();
        }
    }
    
    // Helper method untuk mapping ResultSet ke object Performance
    private Performance mapResultSetToPerformance(ResultSet resultSet) throws Exception{
        Performance performance = new Performance();
        
        performance.setPeriod(resultSet.getString("period"));
        performance.setScore(resultSet.getLong("score"));
        performance.setRemark(resultSet.getString("remark"));

        String createdDate = resultSet.getString("createddate");
        if(createdDate != null) 
            performance.setCreated_date(LocalDate.parse(createdDate));

        performance.setCreated_by(resultSet.getString("createdby"));
        
        int employeeId = resultSet.getInt("employee_id");
        if(!resultSet.wasNull()){
            Employee e = new Employee();
            e.setId(employeeId);
            e.setName(resultSet.getString("employee_name"));
            performance.setEmployee(e);
        }
        
        return performance;
    }
}
