public class Student {

    int studentId;
    String name;
    String branch;
    int year;
    String email;
    double cgpa;

    public Student(int studentId,
                   String name,
                   String branch,
                   int year,
                   String email,
                   double cgpa) {

        this.studentId = studentId;
        this.name = name;
        this.branch = branch;
        this.year = year;
        this.email = email;
        this.cgpa = cgpa;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public String getBranch() {
        return branch;
    }

    public int getYear() {
        return year;
    }

    public String getEmail() {
        return email;
    }

    public double getCgpa() {
        return cgpa;
    }
}