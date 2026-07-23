package co.id.model;

import java.time.LocalDate;

public class Recruitment {
    private int id;
    private String name;
    private String status;
    private LocalDate created_date;
    private LocalDate updated_date;
    private String created_by;
    
    // Relasi Many-to-one
    private Position position;

    public Recruitment() {
    }

    public Recruitment(int id, String name, String status, LocalDate created_date, LocalDate updated_date, String created_by, Position position) {
        this.id = id;
        this.name = name;
        this.status = status;
        this.created_date = created_date;
        this.updated_date = updated_date;
        this.created_by = created_by;
        this.position = position;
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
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

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }
    
    @Override
    public String toString(){
        return "Recruitment[id ="+id+", name ="+name+", status ="+status+", created_date="+created_date+", updated_date="+updated_date+", created_by="+created_by+"]";
    }
}
