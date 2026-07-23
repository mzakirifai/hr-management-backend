package co.id.service;

import co.id.model.Attendance;
import co.id.model.Payroll;
import co.id.model.Performance;
import co.id.model.Recruitment;
import java.util.List;

public interface ReportService {
    public List<Attendance> getAttendanceReport(String employeeName);
    public List<Payroll> getPayrollReport(String employeeName);
    public List<Performance> getPerformanceReport(String employeeName);
    public List<Recruitment> getRecruitmentReport(String positionName);
}
