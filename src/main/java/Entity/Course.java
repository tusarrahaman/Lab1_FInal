package Entity;

public class Course {
    private long id;
    private String courseCode;
    private String courseName;
    private Integer Credit;
    private String Semester;

    public Course(long id, String courseCode, String courseName, Integer credit, String semester) {
        this.id = id;
        this.courseCode = courseCode;
        this.courseName = courseName;
        Credit = credit;
        Semester = semester;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public Integer getCredit() {
        return Credit;
    }

    public void setCredit(Integer credit) {
        Credit = credit;
    }

    public String getSemester() {
        return Semester;
    }

    public void setSemester(String semester) {
        Semester = semester;
    }
}
