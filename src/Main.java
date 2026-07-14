
public class Main {

    // 1 task
    public double aniDarajasi(double a) {
        double a2 = a * a;
        double a4 = a2 * a2;
        double a6 = a4 * a2;
        double a7 = a6 * a;
        return a7;
    }

    // 2 task
    public double smTometr(double a) {
        return a / 100;
    }


    // 3 task

    public int Onxona(int raqam) {
        int yuz = (raqam % 1000) / 100;
        return yuz;
    }

    // task 4

    public int changenum(int n) {
        int birinchi = n / 100;
        int qolgan = n % 100;
        int javob = qolgan * 10 + birinchi;
        return javob;
    }

    // task 5

    public int Reverse(int num) {
        int reverse = 0;
        while (num != 0) {
            int digit = num % 10;      // Get the last digit
            reverse = reverse * 10 + digit;
            num = num / 10;            // Remove the last digit
        }
        return reverse;
    }

    // task 6

    public int multiplication(int n) {

        if (n > 999 && n < 10000) {
            int ming = (n % 10000) / 1000;
            int yuz = (n % 1000) / 100;
            int on = (n % 100) / 10;
            int bir = n % 10;
            return ming * yuz * on * bir;
        } else {
            System.out.println(" Raqam mos emas ");
            return 0;
        }
    }

    // Task 7

    public int adition(int n) {

        if (n > 99 && n < 1000) {

            int yuz = (n % 1000) / 100;
            int on = (n % 100) / 10;
            int bir = n % 10;
            return yuz + on + bir;
        } else {
            System.out.println(" Raqam mos emas ");
            return 0;
        }
    }

    //Task 8

    public double byteToKB(double by) {
        return by * 0.01;
    }

    // Task 9

    public static void vaqt(int seconds) {
        int hour = seconds / 3600;
        int minute = (seconds % 3600) / 60;

        System.out.println(hour + "soat " + minute + " Minut ! ");
    }

    // Task 10

    public  void changeNumber(int a, int b) {
        int sum = a + b;
        a = sum - a;
        b = sum - b;

        System.out.println("A = "+a);
        System.out.println("B = "+b);
    }


}