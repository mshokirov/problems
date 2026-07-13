import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        Main myObj = new Main();
        Scanner sc = new Scanner(System.in);
        System.out.print(" Enter number : ");
        int n = sc.nextInt();
        System.out.println(" Result :  "+ myObj.Reverse(n));
    }
}
