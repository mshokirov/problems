
public class Main {

    // 1 task
    public double aniDarajasi(double a){
        double a2 = a * a;
        double a4 = a2 * a2;
        double a6 = a4 * a2;
        double a7 = a6 * a;
        return a7;
    }

    // 2 task
    public double smTometr(double a){
        return a /100;
    }


    // 3 task

    public int Onxona(int raqam){
        int yuz = (raqam % 1000)/100;
        return yuz;
    }

    // task 4

    public int changenum(int n){
        int birinchi = n / 100;
        int qolgan = n % 100;
        int javob = qolgan * 10 + birinchi;
        return javob;
    }

    // task 5

    public int Reverse(int num  ){
        int reverse = 0;
        while (num != 0) {
            int digit = num % 10;      // Get the last digit
            reverse = reverse * 10 + digit;
            num = num / 10;            // Remove the last digit
        }
        return reverse;
    }
}