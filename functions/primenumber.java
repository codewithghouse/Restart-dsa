package functions;

import java.util.Scanner;

public class Primenumber{
    //function to check the number is prime or not
    public static boolean IsPrime(int n){
        if(n<=1){
            return false;
        }
        if(n==2){
            return true;
        }
        for(int i=2;i<n;i++){
            if(n%i==0){ //yaha pe error aa raha tha apne ku 
                return false;
            }
         
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
System.out.println("enter the number to check the prime ");
int n = sc.nextInt();
//function call 
System.out.println(IsPrime(n));
    }
}