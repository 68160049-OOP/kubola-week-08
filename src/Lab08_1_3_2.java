import java.util.Scanner;

public class Lab08_1_3_2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        Student08_1_3_2 s1;

        s1 = new Student08_1_3_2();

        s1.readData();

        s1.findTotal();

        s1.computeGrade();

        s1.showReport();
    }
}
