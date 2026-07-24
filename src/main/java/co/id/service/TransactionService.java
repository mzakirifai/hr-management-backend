package co.id.service;

import co.id.model.Attendance;
import co.id.model.Payroll;
import co.id.model.Performance;
import co.id.model.Recruitment;
import java.util.List;

/**
 *
 * @author dzikr
 */
public interface TransactionService {
    // Attendance
    public List<Attendance> getAllAttendances();
    public List<Attendance> getAttendanceByEmployee(String employeeName);
    public List<Attendance> getAttendances(int page, int size);
    public List<Attendance> getTodayAttendances();
    public int countAttendances();
    public Attendance getByIdAttendance(int id);
    public void saveOrUpdateAttendance(Attendance attendance);
    public void deleteAttendance(int id);
    
    // Payroll
    public List<Payroll> getAllPayrolls();
    public List<Payroll> getPayrollByEmployee(String employeeName);
    public List<Payroll> getPayrolls(int page, int size);
    public int countPayrolls();
    public Payroll getByIdPayroll(int id);
    public void saveOrUpdatePayroll(Payroll payroll);
    public void deletePayroll(int id);
    
    // Performance
    public List<Performance> getAllPerformances();
    public List<Performance> getPerformanceByEmployee(String employeeName);
    public List<Performance> getPerformances(int page, int size);
    public int countPerformances();
    public Performance getByIdPerformance(int id);
    public void saveOrUpdatePerformance(Performance performance);
    public void deletePerformance(int id);
    
    // Recruitment
    public List<Recruitment> getAllRecruitments();
    public List<Recruitment> getRecruitmentByPosition(String positionName);
    public List<Recruitment> getRecruitments(int page, int size);
    public int countRecruitments();
    public Recruitment getByIdRecruitment(int id);
    public void saveOrUpdateRecruitment(Recruitment recruitment);
    public void deleteRecruitment(int id);
}
