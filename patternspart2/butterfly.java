package patternspart2;
public class Butterfly{
    //function to print the butterfly pattern
    public static void Print_Butterfly(int n){
        //outer loop for first half pattern
        for(int i=1;i<=n;i++){
            //first inner loop for stars
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            //second inner loop for spaces
            for(int k=1;k<=2*(n-i);k++){
                System.out.print(" ");
            }
            //third inner loop for stars
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println(" ");
        }

        //Second outer loop for second half pattern
         for(int i=n;i>=1;i--){
            //first inner loop for stars
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            //second inner loop for spaces
            for(int k=1;k<=2*(n-i);k++){
                System.out.print(" ");
            }
            //third inner loop for stars
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println(" ");
        }
    }
    public static void main(String args[]){
        //function call 
        Print_Butterfly(6);
    }
}