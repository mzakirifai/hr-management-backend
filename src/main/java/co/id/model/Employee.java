package co.id.model;

import java.time.LocalDate;

public class Employee {
    private int id;
    private String code;
    private String name;
    private String address;
    private String phone;
    private String email;
    private String gender;
    private LocalDate hireDate;
    private String status;
    private LocalDate startDate;
    private LocalDate endDate;
    private LocalDate created_date;
    private LocalDate updated_date;
    private String created_by;
    
    // Relasi Many-to-one
    private Contract contract;
    private Position position;
    private Department department;

    public Employee() {
    }

    public Employee(int id, String code, String name, String address, String phone, String email, String gender, LocalDate hireDate, String status, LocalDate startDate, LocalDate endDate, LocalDate created_date, LocalDate updated_date, String created_by, Contract contract, Position position, Department department) {
        this.id = id;
        this.code = code;
        this.name = name;
        this.address = address;
        this.phone = phone;
        this.email = email;
        this.gender = gender;
        this.hireDate = hireDate;
        this.status = status;
        this.startDate = startDate;
        this.endDate = endDate;
        this.created_date = created_date;
        this.updated_date = updated_date;
        this.created_by = created_by;
        this.contract = contract;
        this.position = position;
        this.department = department;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public LocalDate getHireDate() {
        return hireDate;
    }

    public void setHireDate(LocalDate hireDate) {
        this.hireDate = hireDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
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

    public Contract getContract() {
        return contract;
    }

    public void setContract(Contract contract) {
        this.contract = contract;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }
    
    @Override
    public String toString(){
        return "Employee[id ="+id+", code ="+code+", name ="+name+", address ="+address+", phone ="+phone+", email ="+email+", gender ="+gender+", hire_date ="+hireDate+", status ="+status+", start_date ="+startDate+", end_date ="+endDate+", created_date="+created_date+", updated_date="+updated_date+", created_by="+created_by+"]";
    }
}
