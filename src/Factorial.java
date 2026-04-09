import java.util.Scanner;
public class Factorial {

    // TODO: Create a method 'public static long factorial(int n)'
    // It should return the factorial of n.

    
        // TODO: Read input n
        // TODO: Call factorial(n)
        // TODO: Print the result

        public static long factorial(int n){
            int temp=n;
            long fact=1;
            while (temp>1){
                fact=temp*fact;
                temp=temp-1;
            }
            return fact;
        }

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            if (scanner.hasNextInt()) {
                int n = scanner.nextInt();
                long fact = factorial(n);
                System.out.print(fact);
            }
            scanner.close();
        }
    }
    

