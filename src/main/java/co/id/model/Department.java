package co.id.model;

import java.time.LocalDate;

/**
 *
 * @author dzikr
 */
public class Department {
    private int id;
    private String name;
    private LocalDate created_date;
    private LocalDate updated_date;
    private String created_by;

    public Department() {
    }

    public Department(int id, String name, LocalDate created_date, LocalDate updated_date, String created_by) {
        this.id = id;
        this.name = name;
        this.created_date = created_date;
        this.updated_date = updated_date;
        this.created_by = created_by;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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
    
    @Override
    public String toString(){
        return "Department[id="+id+", name="+name+", created_date="+created_date+", updated_date="+updated_date+", created_by="+created_by+"]";
    }
    
}
