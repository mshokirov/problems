import java.util.Scanner;

public class Task8 {
    public static void main(String[] args) {

        Main myObj=new Main();
        Scanner scanner=new Scanner(System.in);
        System.out.print( " Bayt kiriting : " );
        double by=scanner.nextDouble();
        System.out.println(myObj.byteToKB(by));

    }
}
