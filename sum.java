import java.util.*;

public class sum {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int a = sc.nextInt();
        System.out.println("Enter any other number");
        int b = sc.nextInt();
        int sum = a + b;

        System.out.println("The sum of 2 numbers is :" + sum);
        
        sc.close();

    }

}
