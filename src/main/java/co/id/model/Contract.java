package co.id.model;

import java.time.LocalDate;

public class Contract {
    private int id;
    private String type;
    private LocalDate created_date;
    private LocalDate updated_date;
    private String created_by;

    public Contract() {
    }

    public Contract(int id, String type, LocalDate created_date, LocalDate updated_date, String created_by) {
        this.id = id;
        this.type = type;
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

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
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
        return "Contract[id ="+id+", type ="+type+", created_date="+created_date+", updated_date="+updated_date+", created_by="+created_by+"]";
    }
}
