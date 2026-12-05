package functions;

import java.util.Scanner;

public class Primeinrange{
    //function to check the prime number
    public static boolean PrimeCheck(int n){
        if(n==2){
            return true;
        }
        for(int i=2; i<=Math.sqrt(n);i++){
            if(n%i==0){
                return false;
            }

        }
        return true;
    }
    //function to check the prime numbers in the range
    public static int PrimeinRange(int n){
        for(int i=2;i<=n;i++){
            //yahn pe main i send karne ka n send karru tha function ke ander ilsiye error aa raha tha 
          if(PrimeCheck(i)){
            System.out.println(i +" is a prime number");
          }
        }
        return n;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the nnumber for checking the prime number in that range");
        int n = sc.nextInt();
        //function call 
      PrimeinRange(n);
        
    }
}