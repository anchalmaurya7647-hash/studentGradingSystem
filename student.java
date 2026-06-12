class Student {

    private String name;
    private int rollNumber;
    private int[] marks;

    // Constructor
    public Student(String name, int rollNumber, int[] marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    // Calculate average
    public double calculateAverage() {

        int sum = 0;

        for (int mark : marks) {
            sum += mark;
        }

        return (double) sum / marks.length;
    }

    // Calculate grade
    public String calculateGrade() {

        double average = calculateAverage();

        if (average >= 90)
            return "A";
        else if (average >= 75)
            return "B";
        else if (average >= 60)
            return "C";
        else if (average >= 40)
            return "D";
        else
            return "F";
    }

    // Print report card
    public void printReportCard() {

        System.out.println("REPORT CARD" );
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);

        System.out.print("Marks: ");

        for (int mark : marks) {
            System.out.print(mark + " ");
        }

        System.out.println();
        System.out.println("Average: " + calculateAverage());
        System.out.println("Grade: " + calculateGrade());
        System.out.println();
    }
}