import java.util.Scanner;

public class Task10 {
    public static void main(String[] args) {
        Main myObj = new Main();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter A : ");
        int a = sc.nextInt();
        System.out.print("Enter B : ");
        int b = sc.nextInt();
        myObj.changeNumber(a,b);


    }
}
