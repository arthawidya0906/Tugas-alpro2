import java.util.Scanner;

public class Fibonancisum {
    public static int fibonanci(int n) {
        if (n <= 0) {
            return 0;
        } else if (n == 1) {
            return 1;
        } else {
            return fibonanci(n - 1) + fibonanci(n - 2);
        }
    }
    
    public static int fibonanciSum(int n) {
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += fibonanci(i);
        }
        return sum;
    }
    
    public static void displayFibonanciSeries(int n) {
        System.out.print("Deret fibonanci: ");
        for (int i = 0; i < n; i++) {
            System.out.print(fibonanci(i));
            if (i < n - 1) {
                System.out.print(" + ");
            }
        }
        System.out.print(" = " + fibonanciSum(n));
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Jumlah deret fibonanci: ");
        int n = scanner.nextInt();
        
        if (n < 0) {
            System.out.println("Jumlah deret harus non-negatif");
        } else {
            displayFibonanciSeries(n);
        }
        
        scanner.close();
    }
}