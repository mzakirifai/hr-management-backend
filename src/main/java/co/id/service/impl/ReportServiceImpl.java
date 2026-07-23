package co.id.service.impl;

import co.id.dao.ReportDAO;
import co.id.dao.impl.ReportDAOImpl;
import co.id.model.Attendance;
import co.id.model.Payroll;
import co.id.model.Performance;
import co.id.model.Recruitment;
import co.id.service.ReportService;
import java.util.List;


public class ReportServiceImpl implements ReportService{
    private final ReportDAO reportDAO;

    public ReportServiceImpl() {
        reportDAO = new ReportDAOImpl();
    }
    
    

    @Override
    public List<Attendance> getAttendanceReport(String employeeName) {
        return reportDAO.getAttendanceReport(employeeName);
    }

    @Override
    public List<Payroll> getPayrollReport(String employeeName) {
        return reportDAO.getPayrollReport(employeeName);
    }

    @Override
    public List<Performance> getPerformanceReport(String employeeName) {
        return reportDAO.getPerformanceReport(employeeName);
    }
    
    @Override
    public List<Recruitment> getRecruitmentReport(String positionName) {
        return reportDAO.getRecruitmentReport(positionName);
    }
}
