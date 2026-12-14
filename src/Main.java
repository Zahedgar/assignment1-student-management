public class Main {
    public static Student getTopStudent(Student[] arr) {
        Student top = null;
        for (Student s : arr) {
            if (s != null) {
                if (top == null || s.getGpa() > top.getGpa()) {
                    top = s;
                }
            }
        }
        return top;
    }
    public static int countHonors(Student[] arr) {
        int count = 0;
        for (Student s : arr) {
            if (s != null && s.isHonors()) {
                count++;
            }
        }
        return count;
    }
    public static int totalCredits(Student[] arr) {
        int sum = 0;
        for (Student s : arr) {
            if (s != null) {
                sum += s.getCredits();
            }
        }
        return sum;
    }
    public static void main(String[] args) {
        Student s1 = new Student("Aliya Kassenova", "260101", "Big Data Analytics");
        Student s2 = new Student("Arman Serikov", "260102", "Computer Science");
        Student s3 = new Student("Dana Tulegenova", "260103", "Software Engineering");
        Student s4 = new Student("Nurlan Akhmetov", "260104", "Cybersecurity");
        Student s5 = new Student("Madina Omarova", "260105", "Big Data Analytics");
        s1.updateGPA(3.85);
        s1.addCredits(30);
        s2.updateGPA(3.20);
        s2.addCredits(25);
        s3.updateGPA(3.95);
        s3.addCredits(35);
        s4.updateGPA(2.90);
        s4.addCredits(20);
        s5.updateGPA(3.60);
        s5.addCredits(28);
        System.out.println("Student List");
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4);
        System.out.println(s5);
        Course javaCourse = new Course("Object-Oriented Programming", "Dr. Smith", 10);
        javaCourse.addStudent(s1, 0);
        javaCourse.addStudent(s2, 1);
        javaCourse.addStudent(s3, 2);
        javaCourse.addStudent(s4, 3);
        javaCourse.addStudent(s5, 4);
        System.out.println("\nCourse Summary");
        System.out.println(javaCourse);
        System.out.println("Highest Credit Student: " + javaCourse.highestCreditStudent());
        System.out.println("Course Average GPA: " + String.format("%.2f", javaCourse.courseAverageGPA()));
        Student[] studentArray = {s1, s2, s3, s4, s5};
        System.out.println("\nArray Processing Results");
        System.out.println("Top GPA Student: " + getTopStudent(studentArray));
        System.out.println("Honors Students Count: " + countHonors(studentArray));
        System.out.println("Total Credits Earned: " + totalCredits(studentArray));
    }
}