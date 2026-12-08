package patternspart2;
public class Solidrhombus{
    //function to print the solid rhombus pattern]
    public static void Print_SR(int n ){
        //outer loop for rows
        for(int i=1;i<=n;i++){
            //first inner loop for spaces 
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
            //second inner loop for stars
            for(int k=1;k<=n;k++){
                System.out.print("*");
            }
            System.out.println(" ");//this is for next line 
        }
    }
    public static void main(String args[]){
        //function call 
        Print_SR(5);
    }
}