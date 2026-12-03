package functions;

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
        int x=3;
        //function call
        System.out.println(Factorial(x));
    }
}
