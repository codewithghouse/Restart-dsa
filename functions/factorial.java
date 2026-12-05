package functions;

import java.util.Scanner;

public class factorial {
    //function to print the factorial
    public static int Factorial(int x){
        int fact =1;
        for(int i=1;i<=x;i++){
            fact= fact*i;
        }
        return fact;
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the value : ");
        int x=sc.nextInt();
        //function call
        System.out.println(Factorial(x));
    }
}
