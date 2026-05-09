import com.tss.oop.Student;

import java.util.Scanner;

public class MainStudentApp {
    static Scanner scanner =new Scanner(System.in);
    public static void main(String[] args) {
        Student student_1=makeStudent();

        while(true){
            System.out.println("\nMENU============================");
            System.out.println("\n1. Display Student Profile");
            System.out.println("2. Pay Fees");
            System.out.println("3. View Pending Fees");
            System.out.println("4. Update Course");
            System.out.println("5. Exit");
            System.out.print("\n--> Enter Your Choice:");
            int choice=scanner.nextInt();

            switch (choice){
                case 1:
                    System.out.println("\nDisplaying Student's Profile:");
                    student_1.displayProfile();
                    break;

                case 2:
                    System.out.print("Enter Amount to be Paid:");
                    double amount=scanner.nextDouble();
                    student_1.payFees(amount);
                    break;

                case 3:
                    System.out.println("Pending Fees is: Rs. "+student_1.getPendingFees());
                    break;

                case 4:
                    System.out.println("\nUpdating Course...");
                    System.out.print("Enter new Course:");
                    String courseName=scanner.next();
                    student_1.setCourse(courseName);
                    break;

                case 5:
                    System.out.println("EXITING...");
                    return;
                default:
                    System.out.println("Enter Valid option from 1 to 5 ONLY!");

            }
        }
    }
    private static Student makeStudent(){
        Student student=new Student();

        System.out.println("Enter Student Details----->");
        System.out.print("Enter Student ID:");
        int id=scanner.nextInt();
        student.setId(id);
        scanner.nextLine();
        System.out.print("Enter Student Name:");
        String name=scanner.nextLine();
        student.setName(name);

        System.out.print("Enter Course Name:");
        String course=scanner.nextLine();
        student.setCourse(course);

        System.out.print("Enter paid Fees:");
        double paidFees=scanner.nextDouble();
        student.setFeesPaid(paidFees);

        System.out.print("Enter Total Fees:");
        double totalFees=scanner.nextDouble();
        student.setTotalFees(totalFees);

        return student;
    }
}
