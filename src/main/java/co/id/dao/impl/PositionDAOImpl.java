package co.id.dao.impl;

import co.id.config.DatabaseConfiguration;
import co.id.dao.PositionDAO;
import co.id.model.Position;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PositionDAOImpl extends DatabaseConfiguration implements PositionDAO{

    @Override
    public List<Position> getAllPositions() {
        List<Position> positions = new ArrayList<>();
        String sql = "SELECT * FROM mst_position";

        try(Connection connection = getConnection();
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql)){

            while(resultSet.next()){
                positions.add(mapResultSetToPosition(resultSet));
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }

        return positions;
    }

    @Override
    public List<Position> getBy(String keyword) {
        List<Position> positions = new ArrayList<>();
        String sql = "SELECT * FROM mst_position WHERE position_name LIKE ?";

        try(Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){

            preparedStatement.setString(1, "%" + keyword + "%");

            try (ResultSet resultSet = preparedStatement.executeQuery()){
                while(resultSet.next()){
                    positions.add(mapResultSetToPosition(resultSet));
                }
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }

        return positions;
    }

    @Override
    public List<Position> getPositions(int page, int size) {
        List<Position> positions = new ArrayList<>();
        String sql = "SELECT * FROM mst_position ORDER BY position_id LIMIT ? OFFSET ?";

        try(Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){

            preparedStatement.setInt(1, size);
            preparedStatement.setInt(2, (page - 1) * size);

            try(ResultSet resultSet = preparedStatement.executeQuery()){
                while(resultSet.next()){
                    positions.add(mapResultSetToPosition(resultSet));
                }
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }

        return positions;
    }

    @Override
    public int countPositions() {
        String sql = "SELECT COUNT(*) AS total FROM mst_position";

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
    public Position getById(int id) {
        String sql = "SELECT * FROM mst_position WHERE position_id = ?";

        try(Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){

            preparedStatement.setInt(1, id);

            try(ResultSet resultSet = preparedStatement.executeQuery()){
                if(resultSet.next()){
                    return mapResultSetToPosition(resultSet);
                }
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }

        return null;
    }

    @Override
    public void saveOrUpdate(Position position) {
        String sqlInsert = "INSERT INTO mst_position(position_name, base_salary, created_date, updated_date, created_by) VALUES (?, ?, ?, ?, ?)";
        String sqlUpdate = "UPDATE mst_position SET position_name = ?, base_salary = ?, updated_date = ? WHERE position_id = ?";

        try (Connection connection = getConnection()){
            if (position.getId() == 0){
                try (PreparedStatement preparedStatement = connection.prepareStatement(sqlInsert)){
                    preparedStatement.setString(1, position.getName());
                    preparedStatement.setLong(2, position.getSalary());
                    preparedStatement.setObject(3, position.getCreated_date());
                    preparedStatement.setObject(4, null);
                    preparedStatement.setString(5, position.getCreated_by());
                    
                    preparedStatement.executeUpdate();
                }
            }else{
                try(PreparedStatement preparedStatement = connection.prepareStatement(sqlUpdate)){
                    preparedStatement.setString(1, position.getName());
                    preparedStatement.setLong(2, position.getSalary());
                    preparedStatement.setObject(3, position.getUpdated_date());
                    preparedStatement.setInt(4, position.getId());
                    
                    preparedStatement.executeUpdate();
                }
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM mst_position WHERE position_id = ?";

        try(Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){
            preparedStatement.setInt(1, id);
            
            preparedStatement.executeUpdate();
        }catch(Exception exception){
            exception.printStackTrace();
        }
    }
    
    // Helper method untuk mapping ResultSet ke object Position
    private Position mapResultSetToPosition(ResultSet resultSet) throws Exception{
        Position position = new Position();
        position.setId(resultSet.getInt("position_id"));
        position.setName(resultSet.getString("position_name"));
        position.setSalary(resultSet.getInt("base_salary"));

        String createdDate = resultSet.getString("created_date");
        if(createdDate != null) 
            position.setCreated_date(LocalDate.parse(createdDate));

        String updatedDate = resultSet.getString("updated_date");
        if(updatedDate != null) 
            position.setUpdated_date(LocalDate.parse(updatedDate));

        position.setCreated_by(resultSet.getString("created_by"));
        
        return position;
    }
}
