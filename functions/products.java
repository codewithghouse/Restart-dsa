package functions;

import java.util.Scanner;

public class products {
    //function to print the product of 2 numbers
    public static int ProductofNumbers(int a , int b){
        int product =a*b;
        return product;
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the value of a "); 
        int a = sc.nextInt();
        System.out.println("enter the value of b");
        int b = sc.nextInt();
        //function call
        System.out.println(ProductofNumbers(a, b));
       
    }
}
