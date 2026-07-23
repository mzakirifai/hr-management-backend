package co.id.dao;

import co.id.model.Payroll;
import java.util.List;

public interface PayrollDAO {
    public List<Payroll> getAllPayrolls();
    public List<Payroll> getPayrollByEmployee(String employeeName);
    public List<Payroll> getPayrolls(int page, int size);
    public int countPayrolls();
    public Payroll getById(int id);
    public void saveOrUpdate(Payroll payroll);
    public void delete(int id);
}
