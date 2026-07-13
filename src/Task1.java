
import java.util.Scanner;
public class Task1 {
    public static void main(String[] args) {
        Main myObj = new Main();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of a: ");
        Double a = sc.nextDouble();
        System.out.println(myObj.aniDarajasi(a));
    }
}
