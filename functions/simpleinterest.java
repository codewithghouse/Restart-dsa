package functions;

import java.util.Scanner;

public class simpleinterest {
    //function to return the simple interest
    public static int  simpleInterest(int p , int r , int t){
            int si =(p*r*t)/100;
            
            return si;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("enter the principal amount ");
        int p= sc.nextInt();
        System.out.println("enter the rate ");
        int r =sc.nextInt();
        System.out.println("enter the time ");
        int t=sc.nextInt();
        System.out.println("the simple interest is "+simpleInterest(p, r, t)); 
    }
}
