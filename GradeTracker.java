public class GradeTracker {
    public static void main(String[] args) {
        Student s1 = new Student("Abdul Muiz", "24P-3090", new double[]{88.0, 92.0, 85.0});
        Student s2 = new Student("Ali Hassan", "24P-3045", new double[]{78.0, 81.0, 74.0});
        Student s3 = new Student("Sara Khan", "24P-3112", new double[]{91.0, 89.0, 94.0});

        Student[] students = {s1, s2, s3};
        for (Student s : students) {
            System.out.printf("%s (%s) - Average: %.2f%n", s.getName(), s.getRollNumber(), s.average());
        }
    }
}
