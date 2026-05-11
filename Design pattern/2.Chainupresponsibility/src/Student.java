public class Student {

    String name;
    String dept;
    String hall;
    int roll;
    int age;
    double cgpa;

    public Student(String name, String dept, String hall,
                   int roll, double cgpa, int age) {

        this.name = name;
        this.dept = dept;
        this.hall = hall;
        this.roll = roll;
        this.cgpa = cgpa;
        this.age = age;
    }

    public String toString() {
        return "Name: " + name + " \t Roll: " + roll + " \t CGPA: " + cgpa + " \t Age: " + age;
    }
}