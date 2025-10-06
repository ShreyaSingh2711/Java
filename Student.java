public class Student {
    String name;
    int age;

    // Parameterized Constructor
    Student(String n, int a) {
        name = n;   // set name
        age = a;    // set age
    }


    public static void main(String[] args) {
        // Giving values while creating objects
        Student s1 = new Student("asmita", 20);
        Student s2 = new Student("sushmita", 20);
        Student s3 = new Student("shreya", 20);

        System.out.println("Name: " + s1.name + ", Age: " + s1.age);
        System.out.println("Name: " + s2.name + ", Age: " + s2.age);
        System.out.println("Name: " + s3.name + ", Age: " + s3.age);
    }
}

 
    

