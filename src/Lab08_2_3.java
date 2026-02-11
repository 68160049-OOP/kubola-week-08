public class Lab08_2_3 {
    public static void main(String[] args) {

        Student08_2_3 s1;
        Student08_2_3 s2;

        s1 = new Student08_2_3();
        s2 = new Student08_2_3();

        s1.readData();
        s2.readData();

        s1.findTotal();
        s2.findTotal();

        s1.computeGrade();
        s2.computeGrade();

        s1.showReport();
        s2.showReport();
    }
}