public class Student {
    int id;
    String name;
    int marks;

    // Constructor for insert (ID auto-incremented)
    public Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    // Constructor for update/delete if needed
    public Student(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }
}


