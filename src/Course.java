public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;
    public Course(String courseName, String instructor, int size) {
        this.courseName = courseName;
        this.instructor = instructor;
        if (size > 0) {
            this.students = new Student[size];
        } else {
            this.students = new Student[10];
        }
    }
    public String getCourseName() {
        return courseName;
    }
    public void setCourseName(String courseName) {
        if (courseName != null && !courseName.trim().isEmpty()) {
            this.courseName = courseName;
        }
    }
    public String getInstructor() {
        return instructor;
    }
    public void setInstructor(String instructor) {
        if (instructor != null && !instructor.trim().isEmpty()) {
            this.instructor = instructor;
        }
    }
    public Student[] getStudents() {
        return students;
    }
    public void addStudent(Student s, int index) {
        if (s == null) {
            System.out.println("Error: Cannot add a null student.");
            return;
        }
        if (index >= 0 && index < students.length) {
            students[index] = s;
        } else {
            System.out.println("Error: Index " + index + " is out of bounds.");
        }
    }
    public double courseAverageGPA() {
        double sum = 0.0;
        int count = 0;
        for (Student s : students) {
            if (s != null) {
                sum += s.getGpa();
                count++;
            }
        }
        if (count == 0) {
            return 0.0;
        }
        return sum / count;
    }
    public Student highestCreditStudent() {
        Student topStudent = null;
        for (Student s : students) {
            if (s != null) {
                if (topStudent == null || s.getCredits() > topStudent.getCredits()) {
                    topStudent = s;
                }
            }
        }
        return topStudent;
    }
    @Override
    public String toString() {
        int enrolledCount = 0;
        for (Student s : students) {
            if (s != null) {
                enrolledCount++;
            }
        }
        return String.format("Course{courseName='%s', instructor='%s', enrolled=%d/%d, averageGPA=%.2f}",
                courseName, instructor, enrolledCount, students.length, courseAverageGPA());
    }
}