package co.id.dao.impl;

import co.id.config.DatabaseConfiguration;
import co.id.dao.ContractDAO;
import co.id.model.Contract;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ContractDAOImpl extends DatabaseConfiguration implements ContractDAO{

    @Override
    public List<Contract> getAllContracts() {
        List<Contract> contracts = new ArrayList<>();
        String sql = "SELECT * FROM mst_contract";

        try(Connection connection = getConnection();
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql)){

            while(resultSet.next()){
                contracts.add(mapResultSetToContract(resultSet));
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }

        return contracts;
    }

    @Override
    public List<Contract> getBy(String keyword) {
        List<Contract> contracts = new ArrayList<>();
        String sql = "SELECT * FROM mst_contract WHERE contract_type LIKE ?";

        try(Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){

            preparedStatement.setString(1, "%" + keyword + "%");

            try (ResultSet resultSet = preparedStatement.executeQuery()){
                while(resultSet.next()){
                    contracts.add(mapResultSetToContract(resultSet));
                }
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }

        return contracts;
    }

    @Override
    public List<Contract> getContracts(int page, int size) {
        List<Contract> contracts = new ArrayList<>();
        String sql = "SELECT * FROM mst_contract ORDER BY contract_id LIMIT ? OFFSET ?";

        try(Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){

            preparedStatement.setInt(1, size);
            preparedStatement.setInt(2, (page - 1) * size);

            try(ResultSet resultSet = preparedStatement.executeQuery()){
                while(resultSet.next()){
                    contracts.add(mapResultSetToContract(resultSet));
                }
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }

        return contracts;
    }

    @Override
    public int countContracts() {
        String sql = "SELECT COUNT(*) AS total FROM mst_contract";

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
    public Contract getById(int id) {
        String sql = "SELECT * FROM mst_contract WHERE contract_id = ?";

        try(Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){

            preparedStatement.setInt(1, id);

            try(ResultSet resultSet = preparedStatement.executeQuery()){
                if(resultSet.next()){
                    return mapResultSetToContract(resultSet);
                }
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }

        return null;
    }

    @Override
    public void saveOrUpdate(Contract contract) {
        String sqlInsert = "INSERT INTO mst_contract(contract_type, created_date, updated_date, created_by) VALUES (?, ?, ?, ?)";
        String sqlUpdate = "UPDATE mst_contract SET contract_type = ?, updated_date = ? WHERE contract_id = ?";

        try (Connection connection = getConnection()){
            if (contract.getId() == 0){
                try (PreparedStatement preparedStatement = connection.prepareStatement(sqlInsert)){
                    preparedStatement.setString(1, contract.getType());
                    preparedStatement.setObject(2, contract.getCreated_date());
                    preparedStatement.setObject(3, null);
                    preparedStatement.setString(4, contract.getCreated_by());
                    
                    preparedStatement.executeUpdate();
                }
            }else{
                try(PreparedStatement preparedStatement = connection.prepareStatement(sqlUpdate)){
                    preparedStatement.setString(1, contract.getType());
                    preparedStatement.setObject(2, contract.getUpdated_date());
                    preparedStatement.setInt(3, contract.getId());
                    
                    preparedStatement.executeUpdate();
                }
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM mst_contract WHERE contract_id = ?";

        try(Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){
            preparedStatement.setInt(1, id);
            
            preparedStatement.executeUpdate();
        }catch(Exception exception){
            exception.printStackTrace();
        }
    }
    
    // Helper method untuk mapping ResultSet ke object Contract
    private Contract mapResultSetToContract(ResultSet resultSet) throws Exception{
        Contract contract = new Contract();
        contract.setId(resultSet.getInt("contract_id"));
        contract.setType(resultSet.getString("contract_type"));

        String createdDate = resultSet.getString("created_date");
        if(createdDate != null) 
            contract.setCreated_date(LocalDate.parse(createdDate));

        String updatedDate = resultSet.getString("updated_date");
        if(updatedDate != null) 
            contract.setUpdated_date(LocalDate.parse(updatedDate));

        contract.setCreated_by(resultSet.getString("created_by"));
        
        return contract;
    }
}
