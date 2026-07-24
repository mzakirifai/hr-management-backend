package co.id.service.impl;

import co.id.dao.AttendanceDAO;
import co.id.dao.PayrollDAO;
import co.id.dao.PerformanceDAO;
import co.id.dao.RecruitmentDAO;
import co.id.dao.impl.AttendanceDAOImpl;
import co.id.dao.impl.PayrollDAOImpl;
import co.id.dao.impl.PerformanceDAOImpl;
import co.id.dao.impl.RecruitmentDAOImpl;
import co.id.model.Attendance;
import co.id.model.Payroll;
import co.id.model.Performance;
import co.id.model.Recruitment;
import co.id.service.TransactionService;
import java.util.List;

/**
 *
 * @author dzikr
 */
public class TransactionServiceImpl implements TransactionService{
    private final AttendanceDAO attendanceDAO;
    private final PayrollDAO payrollDAO;
    private final PerformanceDAO performanceDAO;
    private final RecruitmentDAO recruitmentDAO;

    public TransactionServiceImpl() {
        attendanceDAO = new AttendanceDAOImpl();
        payrollDAO = new PayrollDAOImpl();
        performanceDAO = new PerformanceDAOImpl();
        recruitmentDAO = new RecruitmentDAOImpl();
    }
    
    // Attendance
    @Override
    public List<Attendance> getAllAttendances() {
        return attendanceDAO.getAllAttendances();
    }

    @Override
    public List<Attendance> getAttendanceByEmployee(String employeeName) {
        return attendanceDAO.getAttendanceByEmployee(employeeName);
    }

    @Override
    public List<Attendance> getAttendances(int page, int size) {
        return attendanceDAO.getAttendances(page, size);
    }
    
    @Override
    public List<Attendance> getTodayAttendances() {
        return attendanceDAO.getTodayAttendances();
    }

    @Override
    public int countAttendances() {
        return attendanceDAO.countAttendances();
    }

    @Override
    public Attendance getByIdAttendance(int id) {
        return attendanceDAO.getById(id);
    }

    @Override
    public void saveOrUpdateAttendance(Attendance attendance) {
        attendanceDAO.saveOrUpdate(attendance);
    }

    @Override
    public void deleteAttendance(int id) {
        attendanceDAO.delete(id);
    }

    // Payroll
    @Override
    public List<Payroll> getAllPayrolls() {
        return payrollDAO.getAllPayrolls();
    }

    @Override
    public List<Payroll> getPayrollByEmployee(String employeeName) {
        return payrollDAO.getPayrollByEmployee(employeeName);
    }

    @Override
    public List<Payroll> getPayrolls(int page, int size) {
        return payrollDAO.getPayrolls(page, size);
    }

    @Override
    public int countPayrolls() {
        return payrollDAO.countPayrolls();
    }

    @Override
    public Payroll getByIdPayroll(int id) {
        return payrollDAO.getById(id);
    }

    @Override
    public void saveOrUpdatePayroll(Payroll payroll) {
        payrollDAO.saveOrUpdate(payroll);
    }

    @Override
    public void deletePayroll(int id) {
        payrollDAO.delete(id);
    }

    // Performance
    @Override
    public List<Performance> getAllPerformances() {
        return performanceDAO.getAllPerformances();
    }

    @Override
    public List<Performance> getPerformanceByEmployee(String employeeName) {
        return performanceDAO.getPerformanceByEmployee(employeeName);
    }

    @Override
    public List<Performance> getPerformances(int page, int size) {
        return performanceDAO.getPerformances(page, size);
    }

    @Override
    public int countPerformances() {
        return performanceDAO.countPerformances();
    }

    @Override
    public Performance getByIdPerformance(int id) {
        return performanceDAO.getById(id);
    }

    @Override
    public void saveOrUpdatePerformance(Performance performance) {
        performanceDAO.saveOrUpdate(performance);
    }

    @Override
    public void deletePerformance(int id) {
        performanceDAO.delete(id);
    }

    // Recruitment
    @Override
    public List<Recruitment> getAllRecruitments() {
        return recruitmentDAO.getAllRecruitments();
    }

    @Override
    public List<Recruitment> getRecruitmentByPosition(String positionName) {
        return recruitmentDAO.getRecruitmentByPosition(positionName);
    }

    @Override
    public List<Recruitment> getRecruitments(int page, int size) {
        return recruitmentDAO.getRecruitments(page, size);
    }

    @Override
    public int countRecruitments() {
        return recruitmentDAO.countRecruitments();
    }

    @Override
    public Recruitment getByIdRecruitment(int id) {
        return recruitmentDAO.getById(id);
    }

    @Override
    public void saveOrUpdateRecruitment(Recruitment recruitment) {
        recruitmentDAO.saveOrUpdate(recruitment);
    }

    @Override
    public void deleteRecruitment(int id) {
        recruitmentDAO.delete(id);
    }
    
}
