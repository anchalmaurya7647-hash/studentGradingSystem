
public class Main {

    public static void main(String[] args) {

        Student s1 = new Student(
                "Rahul",
                101,
                new int[]{85, 90, 78}
        );

        Student s2 = new Student(
                "Priya",
                102,
                new int[]{95, 92, 88}
        );

        Student s3 = new Student(
                "Aman",
                103,
                new int[]{55, 60, 58}
        );

        s1.printReportCard();
        s2.printReportCard();
        s3.printReportCard();
    }
}