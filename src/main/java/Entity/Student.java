package Entity;

public class Student {
    private Long id;
    private String Name;
    private String email;
    private String Phone;
    private String Department;
    public Student(Long id, String name, String email, String phone, String department) {
        this.Name = name;
        this.email = email;
        this.Phone = phone;
        this.Department = department;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return Phone;
    }

    public void setPhone(String phone) {
        Phone = phone;
    }

    public String getDepartment() {
        return Department;
    }

    public void setDepartment(String department) {
        Department = department;
    }
}
