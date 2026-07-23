package co.id.dao.impl;

import co.id.config.DatabaseConfiguration;
import co.id.dao.PositionDAO;
import co.id.dao.RecruitmentDAO;
import co.id.model.Position;
import co.id.model.Recruitment;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author dzikr
 */
public class RecruitmentDAOImpl extends DatabaseConfiguration implements RecruitmentDAO{

    @Override
    public List<Recruitment> getAllRecruitments() {
        List<Recruitment> recruitments = new ArrayList<>();
        String sql = "SELECT * FROM trx_recruitment";

        try(Connection connection = getConnection();
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql)){

            while(resultSet.next()){
                recruitments.add(mapResultSetToRecruitment(resultSet));
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }

        return recruitments;
    }

    @Override
    public List<Recruitment> getRecruitmentByPosition(String positionName) {
        List<Recruitment> recruitments = new ArrayList<>();
        // String sql = "SELECT * FROM trx_recruitment WHERE position_id = ?";
        String sql = "SELECT r.*, p.position_name " +
                     "FROM trx_recruitment r " +
                     "JOIN mst_position p ON r.position_id = p.position_id " +
                     "WHERE p.position_name LIKE ?";

        try(Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){

            preparedStatement.setString(1, "%" + positionName + "%");

            try (ResultSet resultSet = preparedStatement.executeQuery()){
                while(resultSet.next()){
                    recruitments.add(mapResultSetToRecruitment(resultSet));
                }
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }

        return recruitments;
    }

    @Override
    public List<Recruitment> getRecruitments(int page, int size) {
        List<Recruitment> recruitments = new ArrayList<>();
        // String sql = "SELECT * FROM trx_recruitment ORDER BY recruitment_id LIMIT ? OFFSET ?";
        String sql = "SELECT r.*, p.position_name " +
            "FROM trx_recruitment r " +
            "JOIN mst_position p ON r.position_id = p.position_id " +
            "ORDER BY r.recruitment_id LIMIT ? OFFSET ?";
        
        try(Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){

            preparedStatement.setInt(1, size);
            preparedStatement.setInt(2, (page - 1) * size);

            try(ResultSet resultSet = preparedStatement.executeQuery()){
                while(resultSet.next()){
                    recruitments.add(mapResultSetToRecruitment(resultSet));
                }
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }

        return recruitments;
    }

    @Override
    public int countRecruitments() {
        String sql = "SELECT COUNT(*) AS total FROM trx_recruitment";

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
    public Recruitment getById(int id) {
        String sql = "SELECT * FROM trx_recruitment WHERE recruitment_id = ?";

        try(Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){

            preparedStatement.setInt(1, id);

            try(ResultSet resultSet = preparedStatement.executeQuery()){
                if(resultSet.next()){
                    return mapResultSetToRecruitment(resultSet);
                }
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }

        return null;
    }

    @Override
    public void saveOrUpdate(Recruitment recruitment) {
        String sqlInsert = "INSERT INTO trx_recruitment(candidate_name, status, position_id, createddate, createdby) VALUES (?, ?, ?, ?, ?)";
        String sqlUpdate = "UPDATE trx_recruitment SET name = ?, updateddate = ? WHERE recruitment_id = ?";

        try (Connection connection = getConnection()){
            if (recruitment.getId() == 0){
                try (PreparedStatement preparedStatement = connection.prepareStatement(sqlInsert)){
                    preparedStatement.setString(1, recruitment.getName());
                    preparedStatement.setString(2, recruitment.getStatus());
                    preparedStatement.setInt(3, recruitment.getPosition().getId());
                    preparedStatement.setObject(4, recruitment.getCreated_date());
                    preparedStatement.setString(5, recruitment.getCreated_by());
                    
                    preparedStatement.executeUpdate();
                }
            }else{
                try(PreparedStatement preparedStatement = connection.prepareStatement(sqlUpdate)){
                    preparedStatement.setString(1, recruitment.getName());
                    preparedStatement.setObject(2, recruitment.getUpdated_date());
                    preparedStatement.setInt(3, recruitment.getId());
                    
                    preparedStatement.executeUpdate();
                }
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM trx_recruitment WHERE recruitment_id = ?";

        try(Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){
            preparedStatement.setInt(1, id);
            
            preparedStatement.executeUpdate();
        }catch(Exception exception){
            exception.printStackTrace();
        }
    }
    
    // Helper method untuk mapping ResultSet ke object Recruitment
    private Recruitment mapResultSetToRecruitment(ResultSet resultSet) throws Exception{
        Recruitment recruitment = new Recruitment();
        recruitment.setId(resultSet.getInt("recruitment_id"));
        recruitment.setName(resultSet.getString("candidate_name"));
        recruitment.setStatus(resultSet.getString("status"));

        String createdDate = resultSet.getString("createddate");
        if(createdDate != null) 
            recruitment.setCreated_date(LocalDate.parse(createdDate));

        String updatedDate = resultSet.getString("updateddate");
        if(updatedDate != null) 
            recruitment.setUpdated_date(LocalDate.parse(updatedDate));

        recruitment.setCreated_by(resultSet.getString("createdby"));
        
        int positionId = resultSet.getInt("position_id");
        if(!resultSet.wasNull()){
            Position p = new Position();
            p.setId(positionId);
            p.setName(resultSet.getString("position_name"));
            recruitment.setPosition(p);
        }
        
        return recruitment;
    }
}
