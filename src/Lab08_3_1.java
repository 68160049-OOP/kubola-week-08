import java.util.Scanner;

public class Lab08_3_1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int id, mid, fin, hw, total;
        String firstname, lastname;
        char grade;

        System.out.println("This program to compute grade for 10 students.");

        for (int i = 1; i <= 10; i++) {
            System.out.println("\n--- Entering data for Student #" + i + " ---");

            System.out.print("Enter student id: ");
            id = sc.nextInt();
            System.out.print("Enter student firstname: ");
            firstname = sc.next();
            System.out.print("Enter student lastname: ");
            lastname = sc.next();
            System.out.print("Enter mid [30]: ");
            mid = sc.nextInt();
            System.out.print("Enter fin [30]: ");
            fin = sc.nextInt();
            System.out.print("Enter hw [30]: ");
            hw = sc.nextInt();

            total = mid + fin + hw;

            if (total >= 80) grade = 'A';
            else if (total >= 70) grade = 'B';
            else if (total >= 60) grade = 'C';
            else if (total >= 50) grade = 'D';
            else grade = 'F';

            System.out.println("---------------------- Grade Report ----------------------");
            System.out.println("ID: " + id);
            System.out.println("Name: " + firstname + " " + lastname);
            System.out.println("Midterm: " + mid);
            System.out.println("Final: " + fin);
            System.out.println("Homework: " + hw);
            System.out.println("----------------------------------------------------------");
            System.out.println("Total: " + total);
            System.out.println("Grade: " + grade);
            System.out.println("----------------------------------------------------------");
        }

        sc.close();
    }
}