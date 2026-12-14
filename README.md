# Assignment 1: Student Management System

## A. Project Overview
This is my first Java program. It is a console application for managing students and courses using basic OOP concepts like classes, objects, encapsulation, and arrays. The program creates student objects, updates their GPA and credits, adds them to a course, and calculates average GPA, total credits, and honors students.

## B. Class Descriptions
The Student class stores private fields for name, id, major, gpa, and credits. The constructor sets name, id, and major, while gpa starts at 0.0 and credits at 0. It has getters and setters with basic validation so negative credits or invalid GPAs cannot be added, plus addCredits(), updateGPA(), isHonors(), and toString().

The Course class has private fields for courseName, instructor, and an array of Student objects (students[]). This shows composition because a Course contains Student objects inside it. It includes addStudent() to insert students by index, courseAverageGPA(), highestCreditStudent(), and toString().

The Main class creates five students, updates their data, puts them into a course, and prints the results. It also has three static methods (getTopStudent, countHonors, totalCredits) to process a student array.

## C. Instructions to Compile and Run
Go to the src folder in terminal and run:
javac *.java
java Main

## D. Screenshots
![Program Output](docs/screenshots/output.png)

## E. Reflection
Before this class I only used C++, so writing in Java was new for me. It was unusual at first that everything has to be inside a class and objects are created with new as references instead of directly on the stack.

The hardest part was working with object arrays in Course because empty slots are null, which caused NullPointerException until I added null checks in the loops. Using private fields and getters/setters helped prevent invalid inputs from breaking the data.