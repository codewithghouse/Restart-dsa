package functions;
public class Binomial{
    //function to calculate the factorial
    public static int Factorial(int x){
        int fact=1;
        for(int i=1;i<=x;i++){
            fact = fact * i;
        }
        return fact;
    }
    //binomial function
    public static int BinCoeff(int n , int r){
        int n_fact = Factorial(n);
        int r_fact = Factorial(r);
        int nmr= Factorial(n-r);

        int bc = n_fact/(r_fact*nmr);
        return bc;
    }
    public static void main(String args[]){
        System.out.println(BinCoeff(5, 2));
    }
}