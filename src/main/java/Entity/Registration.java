package Entity;

import java.time.LocalDate;

public class Registration {

   private long id;
   private Long StudentId;
   private Long CourseId;
   private LocalDate registrationDate;
   private String status;

    public Registration(long id, Long studentId, Long courseId, LocalDate registrationDate, String status) {
        this.id = id;
        StudentId = studentId;
        CourseId = courseId;
        this.registrationDate = registrationDate;
        this.status = status;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Long getStudentId() {
        return StudentId;
    }

    public void setStudentId(Long studentId) {
        StudentId = studentId;
    }

    public Long getCourseId() {
        return CourseId;
    }

    public void setCourseId(Long courseId) {
        CourseId = courseId;
    }

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(LocalDate registrationDate) {
        this.registrationDate = registrationDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
