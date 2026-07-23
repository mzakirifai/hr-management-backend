
package co.id.model;

import java.time.LocalDate;


public class Payroll {
    private int id;
    private String period;
    private Long salary;
    private Long allowance;
    private Long deduction;
    private Long bpjs;
    private Long taxPph21;
    private Long netSalary;
    private LocalDate created_date;
    private LocalDate updated_date;
    private String created_by;
    
    // Relasi Many-to-one
    private Employee employee;

    public Payroll() {
    }

    public Payroll(int id, String period, Long salary, Long allowance, Long deduction, Long bpjs, Long taxPph21, Long netSalary, LocalDate created_date, LocalDate updated_date, String created_by, Employee employee) {
        this.id = id;
        this.period = period;
        this.salary = salary;
        this.allowance = allowance;
        this.deduction = deduction;
        this.bpjs = bpjs;
        this.taxPph21 = taxPph21;
        this.netSalary = netSalary;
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

    public String getPeriod() {
        return period;
    }

    public void setPeriod(String period) {
        this.period = period;
    }

    public Long getSalary() {
        return salary;
    }

    public void setSalary(Long salary) {
        this.salary = salary;
    }

    public Long getAllowance() {
        return allowance;
    }

    public void setAllowance(Long allowance) {
        this.allowance = allowance;
    }

    public Long getDeduction() {
        return deduction;
    }

    public void setDeduction(Long deduction) {
        this.deduction = deduction;
    }

    public Long getBpjs() {
        return bpjs;
    }

    public void setBpjs(Long bpjs) {
        this.bpjs = bpjs;
    }

    public Long getTaxPph21() {
        return taxPph21;
    }

    public void setTaxPph21(Long taxPph21) {
        this.taxPph21 = taxPph21;
    }

    public Long getNetSalary() {
        return netSalary;
    }

    public void setNetSalary(Long netSalary) {
        this.netSalary = netSalary;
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
        return "Payroll[id ="+id+", period ="+period+", salary ="+salary+", allowance ="+allowance+", deduction ="+deduction+", bpjs ="+bpjs+", taxPph21 ="+taxPph21+", netSalary ="+netSalary+", created_date="+created_date+", updated_date="+updated_date+", created_by="+created_by+"]";
    }
}
