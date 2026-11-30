public class Student {
    private String name;
    private String rollNo;
    private int marks;

    public Student(String name, String rollNo, int marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }

    public double average() {
        return marks;
    }

    public String getName() { return name; }
    public String getRollNo() { return rollNo; }
    public int getMarks() { return marks; }
}
