import java.util.Scanner;

public class HinhChuNhat {
    public static void main(String[] args) {
        Scanner ip = new Scanner(System.in);
        int a = ip.nextInt();
        int b = ip.nextInt();

        if (a <= 0 || b <= 0) {
            System.out.println("0");
        } else {
            int chuvi = (a + b) * 2;
            int dientich = a * b;
            System.out.println(chuvi + " " + dientich);
        }
        ip.close();
    }
}