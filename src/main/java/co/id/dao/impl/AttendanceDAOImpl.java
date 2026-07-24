package co.id.dao.impl;

import co.id.config.DatabaseConfiguration;
import co.id.dao.AttendanceDAO;
import co.id.model.Attendance;
import co.id.model.Employee;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;


public class AttendanceDAOImpl extends DatabaseConfiguration implements AttendanceDAO{

    @Override
    public List<Attendance> getAllAttendances() {
        List<Attendance> attendances = new ArrayList<>();
        String sql = "SELECT * FROM trx_attendance";

        try(Connection connection = getConnection();
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql)){

            while(resultSet.next()){
                attendances.add(mapResultSetToAttendance(resultSet));
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }

        return attendances;
    }

    @Override
    public List<Attendance> getAttendanceByEmployee(String employeeName) {
        List<Attendance> attendances = new ArrayList<>();
        // String sql = "SELECT * FROM trx_attendance WHERE employee_id = ?";
        String sql = "SELECT a.*, e.employee_name " +
                     "FROM trx_attendance a " +
                     "JOIN mst_employee e ON a.employee_id = e.employee_id " +
                     "WHERE e.employee_name LIKE ?";

        try(Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){

            preparedStatement.setString(1, "%" + employeeName + "%");

            try (ResultSet resultSet = preparedStatement.executeQuery()){
                while(resultSet.next()){
                    attendances.add(mapResultSetToAttendance(resultSet));
                }
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }

        return attendances;
    }

    @Override
    public List<Attendance> getAttendances(int page, int size) {
        List<Attendance> attendances = new ArrayList<>();
        // String sql = "SELECT * FROM trx_attendance ORDER BY attendance_id LIMIT ? OFFSET ?";
        String sql = "SELECT a.*, e.employee_name " +
            "FROM trx_attendance a " +
            "JOIN mst_employee e ON a.employee_id = e.employee_id " +
            "ORDER BY a.attendance_id LIMIT ? OFFSET ?";
        
        try(Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){

            preparedStatement.setInt(1, size);
            preparedStatement.setInt(2, (page - 1) * size);

            try(ResultSet resultSet = preparedStatement.executeQuery()){
                while(resultSet.next()){
                    attendances.add(mapResultSetToAttendance(resultSet));
                }
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }

        return attendances;
    }

    @Override
    public List<Attendance> getTodayAttendances() {
        List<Attendance> attendances = new ArrayList<>();
        String sql = "SELECT a.*, e.employee_name " +
            "FROM trx_attendance a " +
            "JOIN mst_employee e ON a.employee_id = e.employee_id " +
            "WHERE a.date = ? " +
            "ORDER BY a.attendance_id DESC";

        try(Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){
            preparedStatement.setString(1, LocalDate.now().toString());
            try(ResultSet resultSet = preparedStatement.executeQuery()){
                while(resultSet.next()){
                    attendances.add(mapResultSetToAttendance(resultSet));
                }
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }
        return attendances;
    }

    @Override
    public int countAttendances() {
        String sql = "SELECT COUNT(*) AS total FROM trx_attendance";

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
    public Attendance getById(int id) {
        String sql = "SELECT * FROM trx_attendance WHERE attendance_id = ?";

        try(Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){

            preparedStatement.setInt(1, id);

            try(ResultSet resultSet = preparedStatement.executeQuery()){
                if(resultSet.next()){
                    return mapResultSetToAttendance(resultSet);
                }
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }

        return null;
    }

    @Override
    public void saveOrUpdate(Attendance attendance) {
        String sqlInsert = "INSERT INTO trx_attendance(date, check_in, check_out, overtime_hour, leave_type, employee_id, createddate, updateddate, createdby) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        String sqlUpdate = "UPDATE trx_attendance SET date = ?, updateddate = ? WHERE attendance_id = ?";

        try (Connection connection = getConnection()){
            if (attendance.getId() == 0){
                try (PreparedStatement preparedStatement = connection.prepareStatement(sqlInsert)){
                    preparedStatement.setObject(1, attendance.getDate());
                    preparedStatement.setObject(2, attendance.getCheckIn());
                    preparedStatement.setObject(3, attendance.getCheckOut());
                    preparedStatement.setLong(4, attendance.getOvertimeHour());
                    preparedStatement.setString(5, attendance.getLeaveType());
                    preparedStatement.setInt(6, attendance.getEmployee().getId());
                    preparedStatement.setObject(7, attendance.getCreated_date());
                    preparedStatement.setObject(8, null);
                    preparedStatement.setString(9, attendance.getCreated_by());
                    
                    preparedStatement.executeUpdate();
                }
            }else{
                try(PreparedStatement preparedStatement = connection.prepareStatement(sqlUpdate)){
                    preparedStatement.setObject(1, attendance.getDate());
                    preparedStatement.setObject(2, attendance.getUpdated_date());
                    preparedStatement.setInt(3, attendance.getId());
                    
                    preparedStatement.executeUpdate();
                }
            }
        }catch(Exception exception){
            exception.printStackTrace();
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM trx_attendance WHERE attendance_id = ?";

        try(Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){
            preparedStatement.setInt(1, id);
            
            preparedStatement.executeUpdate();
        }catch(Exception exception){
            exception.printStackTrace();
        }
    }
    
    // Helper method untuk mapping ResultSet ke object Attendance
    private Attendance mapBasicResultSetToAttendance(ResultSet resultSet) throws Exception{
        Attendance attendance = new Attendance();
        attendance.setId(resultSet.getInt("attendance_id"));
        
        String date = resultSet.getString("date");
        if(date != null) 
            attendance.setDate(LocalDate.parse(date));
        
        String checkIn = resultSet.getString("check_in");
        if(checkIn != null) 
            attendance.setCheckIn(LocalTime.parse(checkIn));
        
        String checkOut = resultSet.getString("check_out");
        if(checkOut != null) 
            attendance.setCheckOut(LocalTime.parse(checkOut));
        
        attendance.setOvertimeHour(resultSet.getLong("overtime_hour"));
        attendance.setLeaveType(resultSet.getString("leave_type"));
        
        String createdDate = resultSet.getString("createddate");
        if(createdDate != null) 
            attendance.setCreated_date(LocalDate.parse(createdDate));

        String updatedDate = resultSet.getString("updateddate");
        if(updatedDate != null) 
            attendance.setUpdated_date(LocalDate.parse(updatedDate));

        attendance.setCreated_by(resultSet.getString("createdby"));
        
        return attendance;
    }
    
    // Helper method untuk mapping ResultSet ke object Attendance
    private Attendance mapResultSetToAttendance(ResultSet resultSet) throws Exception{
        Attendance attendance = new Attendance();
        
        String date = resultSet.getString("date");
        if(date != null) 
            attendance.setDate(LocalDate.parse(date));
        
        String checkIn = resultSet.getString("check_in");
        if(checkIn != null) 
            attendance.setCheckIn(LocalTime.parse(checkIn));
        
        String checkOut = resultSet.getString("check_out");
        if(checkOut != null) 
            attendance.setCheckOut(LocalTime.parse(checkOut));
        
        attendance.setOvertimeHour(resultSet.getLong("overtime_hour"));
        attendance.setLeaveType(resultSet.getString("leave_type"));

        String createdDate = resultSet.getString("createddate");
        if(createdDate != null) 
            attendance.setCreated_date(LocalDate.parse(createdDate));

        String updatedDate = resultSet.getString("updateddate");
        if(updatedDate != null) 
            attendance.setUpdated_date(LocalDate.parse(updatedDate));

        attendance.setCreated_by(resultSet.getString("createdby"));
        
        int employeeId = resultSet.getInt("employee_id");
        if(!resultSet.wasNull()){
            Employee e = new Employee();
            e.setId(employeeId);
            e.setName(resultSet.getString("employee_name"));
            attendance.setEmployee(e);
        }

        return attendance;
    }
}
