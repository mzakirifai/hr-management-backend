package co.id.model;

import java.time.LocalDate;

public class Performance {
    private int id;
    private String period;
    private Long score;
    private String remark;
    private LocalDate created_date;
    private LocalDate updated_date;
    private String created_by;
    
    // Relasi Many-to-one
    private Employee employee;

    public Performance() {
    }

    public Performance(int id, String period, Long score, String remark, LocalDate created_date, LocalDate updated_date, String created_by, Employee employee) {
        this.id = id;
        this.period = period;
        this.score = score;
        this.remark = remark;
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

    public Long getScore() {
        return score;
    }

    public void setScore(Long score) {
        this.score = score;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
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
        return "Performance[id ="+id+", period ="+period+", score ="+score+", remark ="+remark+", created_date="+created_date+", updated_date="+updated_date+", created_by="+created_by+"]";
    }
}
