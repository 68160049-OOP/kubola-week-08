public class Lab08_3_3 {
    public static void main(String[] args) {
        Student08_3_3 s[];

        s = new Student08_3_3[10];

        for (int i = 0; i < 10; i++) {
            s[i] = new Student08_3_3();
            s[i].readData();
            s[i].findTotal();
            s[i].computeGrade();
        }

        for (int i = 0; i < 10; i++) {
            s[i].showReport();
        }
    }
}