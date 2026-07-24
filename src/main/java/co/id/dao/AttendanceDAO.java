package co.id.dao;

import co.id.model.Attendance;
import java.util.List;

public interface AttendanceDAO {
    public List<Attendance> getAllAttendances();
    public List<Attendance> getAttendanceByEmployee(String employeeName);
    public List<Attendance> getAttendances(int page, int size);
    public List<Attendance> getTodayAttendances();
    public int countAttendances();
    public Attendance getById(int id);
    public void saveOrUpdate(Attendance attendance);
    public void delete(int id);
}
