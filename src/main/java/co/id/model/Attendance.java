package co.id.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Attendance {
    private int id;
    private LocalDate date;
    private LocalTime checkIn;
    private LocalTime checkOut;
    private Long overtimeHour;
    private String leaveType;
    private LocalDate created_date;
    private LocalDate updated_date;
    private String created_by;
    
    // Relasi Many-To-One
    private Employee employee;

    public Attendance() {
    }

    public Attendance(int id, LocalDate date, LocalTime checkIn, LocalTime checkOut, Long overtimeHour, String leaveType, LocalDate created_date, LocalDate updated_date, String created_by, Employee employee) {
        this.id = id;
        this.date = date;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.overtimeHour = overtimeHour;
        this.leaveType = leaveType;
        this.created_date = created_date;
        this.updated_date = updated_date;
        this.created_by = created_by;
        this.employee = employee;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public LocalTime getCheckIn() {
        return checkIn;
    }

    public void setCheckIn(LocalTime checkIn) {
        this.checkIn = checkIn;
    }

    public LocalTime getCheckOut() {
        return checkOut;
    }

    public void setCheckOut(LocalTime checkOut) {
        this.checkOut = checkOut;
    }

    public Long getOvertimeHour() {
        return overtimeHour;
    }

    public void setOvertimeHour(Long overtimeHour) {
        this.overtimeHour = overtimeHour;
    }

    public String getLeaveType() {
        return leaveType;
    }

    public void setLeaveType(String leaveType) {
        this.leaveType = leaveType;
    }

    public LocalDate getCreated_date() {
        return created_date;
    }

    public void setCreated_date(LocalDate created_date) {
        this.created_date = created_date;
    }

    public LocalDate getUpdated_date() {
        return updated_date;
    }

    public void setUpdated_date(LocalDate updated_date) {
        this.updated_date = updated_date;
    }

    public String getCreated_by() {
        return created_by;
    }

    public void setCreated_by(String created_by) {
        this.created_by = created_by;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }
    
    @Override
    public String toString(){
        return "Attendance[id ="+id+", date ="+date+", check_in ="+checkIn+", check_out ="+checkOut+", overtime_hour ="+overtimeHour+", leave_type ="+leaveType+", created_date="+created_date+", updated_date="+updated_date+", created_by="+created_by+"]";
    }
}
