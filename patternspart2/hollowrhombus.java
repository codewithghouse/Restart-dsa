package patternspart2;
public class Hollowrhombus{
    //function to print the hollow ractangle pattern hollow means space rehti beech me pattern.

      public static void Print_HR(int n ){
        //outer loop for rows
        for(int i=1;i<=n;i++){
            //first inner loop for spaces 
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
            //second inner loop for stars
            for(int k=1;k<=n;k++){
                if(i==1 || k==1||i==n||k==n){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println(" ");//this is for next line 
        }
    }
    public static void main(String[] args) {
        //function call
        Print_HR(5);
    }
}