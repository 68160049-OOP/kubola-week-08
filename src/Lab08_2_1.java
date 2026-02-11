import java.util.Scanner;

public class Lab08_2_1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int id1, mid1, fin1, hw1, total1;
        String firstname1, lastname1;
        char grade1;

        int id2, mid2, fin2, hw2, total2;
        String firstname2, lastname2;
        char grade2;

        System.out.println("This program to compute grade for 2 students.");

        System.out.println("\n--- Student 1 ---");
        System.out.print("Enter student id: ");
        id1 = sc.nextInt();
        System.out.print("Enter student firstname: ");
        firstname1 = sc.next();
        System.out.print("Enter student lastname: ");
        lastname1 = sc.next();
        System.out.print("Enter mid [30]: ");
        mid1 = sc.nextInt();
        System.out.print("Enter fin [30]: ");
        fin1 = sc.nextInt();
        System.out.print("Enter hw [30]: ");
        hw1 = sc.nextInt();

        total1 = mid1 + fin1 + hw1;
        grade1 = calculateGrade(total1);

        System.out.println("\n--- Student 2 ---");
        System.out.print("Enter student id: ");
        id2 = sc.nextInt();
        System.out.print("Enter student firstname: ");
        firstname2 = sc.next();
        System.out.print("Enter student lastname: ");
        lastname2 = sc.next();
        System.out.print("Enter mid [30]: ");
        mid2 = sc.nextInt();
        System.out.print("Enter fin [30]: ");
        fin2 = sc.nextInt();
        System.out.print("Enter hw [30]: ");
        hw2 = sc.nextInt();

        total2 = mid2 + fin2 + hw2;
        grade2 = calculateGrade(total2);

        System.out.println("\n---------------------- Grade Report ----------------------");
        System.out.printf("%-10s %-20s %-10s %-5s\n", "ID", "Name", "Total", "Grade");
        System.out.println("----------------------------------------------------------");
        System.out.printf("%-10d %-20s %-10d %-5c\n", id1, (firstname1 + " " + lastname1), total1, grade1);
        System.out.printf("%-10d %-20s %-10d %-5c\n", id2, (firstname2 + " " + lastname2), total2, grade2);
        System.out.println("----------------------------------------------------------");

        sc.close();
    }

    public static char calculateGrade(int total) {
        if (total >= 80) return 'A';
        else if (total >= 70) return 'B';
        else if (total >= 60) return 'C';
        else if (total >= 50) return 'D';
        else return 'F';
    }
}