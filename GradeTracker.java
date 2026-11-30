public class GradeTracker {
    public static void main(String[] args) {
        Student s1 = new Student("Alice", "R001", 85);
        Student s2 = new Student("Bob", "R002", 72);
        Student s3 = new Student("Carol", "R003", 90);

        System.out.println(s1.getName() + " (" + s1.getRollNo() + ") average: " + s1.average());
        System.out.println(s2.getName() + " (" + s2.getRollNo() + ") average: " + s2.average());
        System.out.println(s3.getName() + " (" + s3.getRollNo() + ") average: " + s3.average());
    }
}
