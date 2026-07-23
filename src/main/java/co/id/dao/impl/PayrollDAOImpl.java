package co.id.dao.impl;

import co.id.config.DatabaseConfiguration;
import co.id.dao.PayrollDAO;
import co.id.model.Employee;
import co.id.model.Payroll;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PayrollDAOImpl extends DatabaseConfiguration implements PayrollDAO{

    @Override
    public List<Payroll> getAllPayrolls() {
        List<Payroll> payrolls = new ArrayList<>();
        String sql = "SELECT * FROM trx_payroll";

        try(Connection connection = getConnection();
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql)){

            while(resultSet.next()){
                payrolls.add(mapResultSetToPayroll(resultSet));
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }

        return payrolls;
    }

    @Override
    public List<Payroll> getPayrollByEmployee(String employeeName) {
        List<Payroll> payrolls = new ArrayList<>();
        // String sql = "SELECT * FROM trx_payroll WHERE employee_id = ?";
        String sql = "SELECT p.*, e.employee_name " +
                     "FROM trx_payroll p " +
                     "JOIN mst_employee e ON p.employee_id = e.employee_id " +
                     "WHERE e.employee_name LIKE ?";

        try(Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){

            preparedStatement.setString(1, "%" + employeeName + "%");

            try (ResultSet resultSet = preparedStatement.executeQuery()){
                while(resultSet.next()){
                    payrolls.add(mapResultSetToPayroll(resultSet));
                }
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }

        return payrolls;
    }

    @Override
    public List<Payroll> getPayrolls(int page, int size) {
        List<Payroll> payrolls = new ArrayList<>();
        //String sql = "SELECT * FROM trx_payroll ORDER BY payroll_id LIMIT ? OFFSET ?";
        String sql = "SELECT p.*, e.employee_name " +
            "FROM trx_payroll p " +
            "JOIN mst_employee e ON p.employee_id = e.employee_id " +
            "ORDER BY p.payroll_id LIMIT ? OFFSET ?";
        
        try(Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){

            preparedStatement.setInt(1, size);
            preparedStatement.setInt(2, (page - 1) * size);

            try(ResultSet resultSet = preparedStatement.executeQuery()){
                while(resultSet.next()){
                    payrolls.add(mapResultSetToPayroll(resultSet));
                }
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }

        return payrolls;
    }

    @Override
    public int countPayrolls() {
        String sql = "SELECT COUNT(*) AS total FROM trx_payroll";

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
    public Payroll getById(int id) {
        String sql = "SELECT * FROM trx_payroll WHERE payroll_id = ?";

        try(Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){

            preparedStatement.setInt(1, id);

            try(ResultSet resultSet = preparedStatement.executeQuery()){
                if(resultSet.next()){
                    return mapResultSetToPayroll(resultSet);
                }
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }

        return null;
    }

    @Override
    public void saveOrUpdate(Payroll payroll) {
        String sqlInsert = "INSERT INTO trx_payroll(period, base_salary, allowance, deduction, bpjs, tax_pph21, net_salary, employee_id, createddate, createdby) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        String sqlUpdate = "UPDATE trx_payroll SET period = ?, base_salary = ?, allowance = ?, deduction = ?, bpjs = ?, tax_pph21 = ?, net_salary =? updated_date = ? WHERE payroll_id = ?";

        try (Connection connection = getConnection()){
            if (payroll.getId() == 0){
                try (PreparedStatement preparedStatement = connection.prepareStatement(sqlInsert)){
                    preparedStatement.setString(1, payroll.getPeriod());
                    preparedStatement.setLong(2, payroll.getSalary());
                    preparedStatement.setLong(3, payroll.getAllowance());
                    preparedStatement.setLong(4, payroll.getDeduction());
                    preparedStatement.setLong(5, payroll.getBpjs());
                    preparedStatement.setLong(6, payroll.getTaxPph21());
                    preparedStatement.setLong(7, payroll.getNetSalary());
                    preparedStatement.setInt(8, payroll.getEmployee().getId());
                    preparedStatement.setObject(9, payroll.getCreated_date());
                    preparedStatement.setString(10, payroll.getCreated_by());
                    
                    preparedStatement.executeUpdate();
                }
            }else{
                try(PreparedStatement preparedStatement = connection.prepareStatement(sqlUpdate)){
                    preparedStatement.setString(1, payroll.getPeriod());
                    preparedStatement.setObject(2, payroll.getUpdated_date());
                    preparedStatement.setInt(3, payroll.getId());
                    
                    preparedStatement.executeUpdate();
                }
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM trx_payroll WHERE payroll_id = ?";

        try(Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){
            preparedStatement.setInt(1, id);
            
            preparedStatement.executeUpdate();
        }catch(Exception exception){
            exception.printStackTrace();
        }
    }
    
    // Helper method untuk mapping ResultSet ke object Payroll
    private Payroll mapBasicResultSetToPayroll(ResultSet resultSet) throws Exception{
        Payroll payroll = new Payroll();
        payroll.setId(resultSet.getInt("payroll_id"));
        payroll.setPeriod(resultSet.getString("period"));
        payroll.setSalary(resultSet.getLong("base_salary"));
        payroll.setAllowance(resultSet.getLong("allowance"));
        payroll.setDeduction(resultSet.getLong("deduction"));
        payroll.setBpjs(resultSet.getLong("bpjs"));
        payroll.setTaxPph21(resultSet.getLong("tax_pph21"));
        payroll.setNetSalary(resultSet.getLong("net_salary"));

        String createdDate = resultSet.getString("createddate");
        if(createdDate != null) 
            payroll.setCreated_date(LocalDate.parse(createdDate));

        String updatedDate = resultSet.getString("updateddate");
        if(updatedDate != null) 
            payroll.setUpdated_date(LocalDate.parse(updatedDate));

        payroll.setCreated_by(resultSet.getString("createdby"));
        
        return payroll;
    }
    
    // Helper method untuk mapping ResultSet ke object Payroll
    private Payroll mapResultSetToPayroll(ResultSet resultSet) throws Exception{
        Payroll payroll = new Payroll();
        payroll.setId(resultSet.getInt("payroll_id"));
        payroll.setPeriod(resultSet.getString("period"));
        payroll.setSalary(resultSet.getLong("base_salary"));
        payroll.setAllowance(resultSet.getLong("allowance"));
        payroll.setDeduction(resultSet.getLong("deduction"));
        payroll.setBpjs(resultSet.getLong("bpjs"));
        payroll.setTaxPph21(resultSet.getLong("tax_pph21"));
        payroll.setNetSalary(resultSet.getLong("net_salary"));

        String createdDate = resultSet.getString("createddate");
        if(createdDate != null) 
            payroll.setCreated_date(LocalDate.parse(createdDate));

        String updatedDate = resultSet.getString("updateddate");
        if(updatedDate != null) 
            payroll.setUpdated_date(LocalDate.parse(updatedDate));

        payroll.setCreated_by(resultSet.getString("createdby"));
         
        Employee employee = new Employee();
        employee.setId(resultSet.getInt("employee_id"));
        employee.setName(resultSet.getString("employee_name"));
        payroll.setEmployee(employee);
        
        return payroll;
    }
}
