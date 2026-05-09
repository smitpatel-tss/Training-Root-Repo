import com.tss.oop.Student;

import java.util.Scanner;

public class MainStudentAppForAll {
    static Student [] students=new Student[10];
    static Scanner scanner =new Scanner(System.in);
    public static void main(String[] args) {

        System.out.print("How Many Students you want to enter?: ");
        int numOfStudents=scanner.nextInt();

        while(true){
            if(numOfStudents<1 || numOfStudents>10){
                System.out.print("Enter valid number of student(maximum 10 only):");
                numOfStudents=scanner.nextInt();
            }else{
                break;
            }
        }
        int i=0;
        while(i<numOfStudents){
            System.out.println("\nEnter for Student "+(i+1));
            students[i]=makeStudent();
            i++;
        }

        while(true){
            System.out.println("\nMENU============================");
            System.out.println("\n1. Add new Student");
            System.out.println("2. Pay Fees");
            System.out.println("3. View Pending Fees");
            System.out.println("4. Display Any student");
            System.out.println("5. Display All Students");
            System.out.println("6. Exit");
            int choice;

            do {
                System.out.print("\nEnter Your Choice:");
                choice = scanner.nextInt();
            } while (choice != 1 && choice != 2 && choice != 3 && choice != 4 && choice != 5 && choice != 6);


            switch (choice){
                case 1:
                    if(i==10){
                        System.out.println("List is full, you can't enter more!");
                    }else{
                        students[i]=makeStudent();
                        i++;
                    }
                    break;

                case 2:
                    System.out.print("Enter student's number from list: ");
                    int iForFeesPaying=scanner.nextInt();
                    System.out.print("Enter Amount to be Paid:");
                    double amount=scanner.nextDouble();
                    students[iForFeesPaying-1].payFees(amount);
                    break;

                case 3:
                    System.out.print("Enter student's number from list: ");
                    int iOfPendingFees=scanner.nextInt();
                    System.out.println("Pending Fees is: Rs. "+students[iOfPendingFees-1].getPendingFees());
                    break;

                case 4:
                    System.out.print("Enter student's number from list: ");
                    int iOfDisplay=scanner.nextInt();
                    students[iOfDisplay].displayProfile();
                    break;

                case 5:
                    System.out.println("\nAll students:");
                    System.out.println("No.\tId\tName\tCourse\tFees Paid\tTotal Fees");
                    int index=0;
                    while(index<i){
                        displayStudentTabular(index+1,students[index]);
                        index++;
                    }
                    break;

                case 6:
                    System.out.println("EXITING...");
                    return;
                default:
                    System.out.println("Enter Valid option from 1 to 5 ONLY!");

            }
        }
    }
    private static void displayStudentTabular(int index,Student studentObj){
        System.out.print("\n"+index+"\t"+studentObj.getId()+"\t"+studentObj.getName()+"\t"+studentObj.getCourse()+"\t"+studentObj.getFeesPaid()+"\t"+studentObj.getTotalFees());
    }
    private static Student makeStudent(){
        Student student=new Student();

        System.out.println("Enter Details----->");
        System.out.print("Enter Student ID:");
        int id=scanner.nextInt();

        while(true){
            if(id<=0){
                System.out.print("Enter valid id:");
                id=scanner.nextInt();
            }
            else{
                break;
            }
        }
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

        while(true){
            if(paidFees<=0){
                System.out.print("Enter valid amount:");
                paidFees=scanner.nextInt();
            }
            else{
                break;
            }
        }
        student.setFeesPaid(paidFees);

        System.out.print("Enter Total Fees:");
        double totalFees=scanner.nextDouble();

        while(true){
            if(totalFees<=0){
                System.out.print("Enter valid amount:");
                totalFees=scanner.nextInt();
            }
            else{
                break;
            }
        }
        student.setTotalFees(totalFees);

        return student;
    }
}
