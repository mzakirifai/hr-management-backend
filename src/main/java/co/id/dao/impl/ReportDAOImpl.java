package co.id.dao.impl;

import co.id.config.DatabaseConfiguration;
import co.id.dao.ReportDAO;
import co.id.model.Attendance;
import co.id.model.Position;
import co.id.model.Employee;
import co.id.model.Payroll;
import co.id.model.Performance;
import co.id.model.Recruitment;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;


public class ReportDAOImpl extends DatabaseConfiguration implements ReportDAO{

    @Override
    public List<Attendance> getAttendanceReport(String employeeName) {
        List<Attendance> attendances = new ArrayList<>();
        String sql = "SELECT a.*, e.employee_name " +
                    "FROM trx_attendance a " +
                    "JOIN mst_employee e ON a.employee_id = e.employee_id " +
                    "WHERE e.employee_name LIKE ? ORDER BY a.date DESC";

        try(Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){

            preparedStatement.setString(1, "%" + employeeName + "%");
            try (ResultSet resultSet = preparedStatement.executeQuery()){
                while(resultSet.next()){
                    Attendance att = new Attendance();
                    att.setId(resultSet.getInt("attendance_id"));
                    att.setDate(LocalDate.parse(resultSet.getString("date")));
                    att.setCheckIn(LocalTime.parse(resultSet.getString("check_in")));
                    att.setCheckOut(LocalTime.parse(resultSet.getString("check_out")));
                    att.setOvertimeHour(resultSet.getLong("overtime_hour"));
                    att.setLeaveType(resultSet.getString("leave_type"));
                    
                    Employee emp = new Employee();
                    emp.setId(resultSet.getInt("employee_id"));
                    emp.setName(resultSet.getString("employee_name"));
                    att.setEmployee(emp);
                    
                    attendances.add(att);
                }
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }

        return attendances;
    }

    //...
    @Override
    public List<Payroll> getPayrollReport(String employeeName) {
        List<Payroll> payrolls = new ArrayList<>();
        String sql = "SELECT p.*, e.employee_name " +
                    "FROM trx_payroll p " +
                    "JOIN mst_employee e ON p.employee_id = e.employee_id " +
                    "WHERE e.employee_name LIKE ? ORDER BY p.period DESC";

        try(Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){

            preparedStatement.setString(1, "%" + employeeName + "%");
            try (ResultSet resultSet = preparedStatement.executeQuery()){
                while(resultSet.next()){
                    Payroll payroll = new Payroll();
                    payroll.setId(resultSet.getInt("payroll_id"));
                    payroll.setPeriod(resultSet.getString("period"));
                    payroll.setSalary(resultSet.getLong("base_salary"));
                    payroll.setAllowance(resultSet.getLong("allowance"));
                    payroll.setDeduction(resultSet.getLong("deduction"));
                    payroll.setBpjs(resultSet.getLong("bpjs"));
                    payroll.setTaxPph21(resultSet.getLong("tax_pph21"));
                    payroll.setNetSalary(resultSet.getLong("net_salary"));
                    
                    Employee emp = new Employee();
                    emp.setId(resultSet.getInt("employee_id"));
                    emp.setName(resultSet.getString("employee_name"));
                    payroll.setEmployee(emp);
                    
                    payrolls.add(payroll);
                }
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }

        return payrolls;
    }

    @Override
    public List<Performance> getPerformanceReport(String employeeName) {
        List<Performance> performances = new ArrayList<>();
        String sql = "SELECT pf.*, e.employee_name " +
                    "FROM trx_performance pf " +
                    "JOIN mst_employee e ON pf.employee_id = e.employee_id " +
                    "WHERE e.employee_name LIKE ? ORDER BY pf.period DESC";

        try(Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){

            preparedStatement.setString(1, "%" + employeeName + "%");
            try (ResultSet resultSet = preparedStatement.executeQuery()){
                while(resultSet.next()){
                    Performance perf = new Performance();
                    perf.setId(resultSet.getInt("performance_id"));
                    perf.setPeriod(resultSet.getString("period"));
                    perf.setScore(resultSet.getLong("score"));
                    perf.setRemark(resultSet.getString("remark"));
                    
                    Employee emp = new Employee();
                    emp.setId(resultSet.getInt("employee_id"));
                    emp.setName(resultSet.getString("employee_name"));
                    perf.setEmployee(emp);
                    
                    performances.add(perf);
                }
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }

        return performances;
    }
    
    @Override
    public List<Recruitment> getRecruitmentReport(String positionName) {
        List<Recruitment> recruitments = new ArrayList<>();
        String sql = "SELECT r.*, p.position_name " +
                    "FROM trx_recruitment r " +
                    "JOIN mst_position p ON r.position_id = p.position_id " +
                    "WHERE p.position_name LIKE ? ORDER BY r.candidate_name DESC";

        try(Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){

            preparedStatement.setString(1, "%" + positionName + "%");
            try (ResultSet resultSet = preparedStatement.executeQuery()){
                while(resultSet.next()){
                    Recruitment recruitment = new Recruitment();
                    recruitment.setId(resultSet.getInt("recruitment_id"));
                    recruitment.setName(resultSet.getString("candidate_name"));
                    recruitment.setStatus(resultSet.getString("status"));
                    
                    Position pos = new Position();
                    pos.setId(resultSet.getInt("position_id"));
                    pos.setName(resultSet.getString("position_name"));
                    recruitment.setPosition(pos);
                    
                    recruitments.add(recruitment);
                }
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }

        return recruitments;
    }
}
