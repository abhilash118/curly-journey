import java.util.Scanner;
class question2b {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.print("Enter student roll number: ");
        String rollNumber = input.nextLine();
        System.out.print("Enter student full name: ");
        String fullName = input.nextLine();
        System.out.print("Enter marks in Maths: ");
        double mathsMarks = input.nextDouble();
        System.out.print("Enter marks in Physics: ");
        double physicsMarks = input.nextDouble();
        System.out.print("Enter marks in Java: ");
        double javaMarks = input.nextDouble();
        double totalMarks = mathsMarks + physicsMarks + javaMarks;
        double percentage = (totalMarks / 300) * 100;
        boolean isPass = percentage >= 40;
        System.out.println("Student Full Name: " + fullName);
        System.out.println("Student Roll Number: " + rollNumber);
        System.out.printf("Maths Marks: %.2f\n", mathsMarks);
        System.out.printf("Physics Marks: %.2f\n", physicsMarks);
        System.out.printf("Java Marks: %.2f\n", javaMarks);
        System.out.printf("Total Marks: %.2f\n", totalMarks);
        System.out.printf("Percentage: %.2f%%\n", percentage);
        if (isPass) {
            System.out.println("Status: Pass");
        } else {
            System.out.println("Status: Fail");
        }
        input.close();
    }
}