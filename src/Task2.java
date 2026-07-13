import java.util.Scanner;
public class Task2 {
    public static void main(String[] args) {
        Main myObj = new Main();
        Scanner sc = new Scanner(System.in);
        System.out.print(" Enter sm: ");
        double a = sc.nextDouble();
        System.out.println(" Result  "+myObj.smTometr(a)+" Metr");
    }
}
