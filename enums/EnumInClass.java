class Student
{
    enum Grade
    {
        A, B, C, D, F
    }

    String name;
    Grade grade;

    Student(String name, Grade grade)
    {
        this.name = name;
        this.grade = grade;
    }

    void display()
    {
        System.out.println("Student Name: " + name);
        System.out.println("Grade: " + grade);
    }
}

public class EnumInClass
{
    public static void main(String[] args)
    {
        Student s1 = new Student("Manasa", Student.Grade.A);
        Student s2 = new Student("Priya", Student.Grade.B);

        s1.display();

        System.out.println();

        s2.display();
    }
}
