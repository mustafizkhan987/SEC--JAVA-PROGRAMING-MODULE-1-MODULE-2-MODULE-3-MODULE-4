abstract class Student {
            protected String name;
            protected int rollNumber;
            
            public Student(String name, int rollNumber) {
                        this.name = name;
                        this.rollNumber = rollNumber;
            }
            
            abstract void displayInfo();
            
            public int getRollNumber() {
                        return rollNumber;
            }
}

class UndergraduateStudent extends Student {
            private String major;
            
            public UndergraduateStudent(String name, int rollNumber, String major) {
                        super(name, rollNumber);
                        this.major = major;
            }
            
            @Override
            void displayInfo() {
                        System.out.println("Name: " + name);
                        System.out.println("Roll Number: " + rollNumber);
                        System.out.println("Major: " + major);
            }
}

public class absaract {
            public static void main(String[] args) {
                        UndergraduateStudent student = new UndergraduateStudent("John Doe", 1001, "Computer Science");
                        student.displayInfo();
            }
}