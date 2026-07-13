import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Main myObj = new Main();
        Scanner sc = new Scanner(System.in);
        System.out.print(  " Raqam kiriting : " );
        int raqam = sc.nextInt();
        System.out.println(" Result "+ myObj.changenum(raqam));
    }
}
