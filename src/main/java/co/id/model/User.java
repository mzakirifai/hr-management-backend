package co.id.model;

import java.time.LocalDate;

public class User {
    private int id;
    private String username;
    private String password;
    private String fullName;
    private String role;
    private String photoPath;
    private LocalDate created_date;
    private LocalDate updated_date;
    
    // Relasi Many-to-one
    private Employee employee;

    public User() {
    }

    public User(int id, String username, String password, String fullName, String role, String photoPath, LocalDate created_date, LocalDate updated_date, Employee employee) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.role = role;
        this.photoPath = photoPath;
        this.created_date = created_date;
        this.updated_date = updated_date;
        this.employee = employee;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getPhotoPath() {
        return photoPath;
    }

    public void setPhotoPath(String photoPath) {
        this.photoPath = photoPath;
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

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }
    
    @Override
    public String toString(){
        return "Users[id ="+id+", username ="+username+", password ="+password+", full_name ="+fullName+", role ="+role+", photo_path ="+photoPath+", created_date="+created_date+", updated_date="+updated_date+"]";
    }
}
