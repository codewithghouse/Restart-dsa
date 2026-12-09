package patternspart2;
public class Diamond{
    //function to print the diamond pattern
    public static void Print_diamond(int n){
        //outer loop for rows
        for(int i =1;i<=n;i++){
            //first inner loop for spaces
            for(int j =1;j<=n-i;j++){
                System.out.print(" ");
            }
            //second inner loop for stars
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            //third inner loop for aside stars
            for(int k=1;k<=i-1;k++){
                System.out.print("*");
            }
            System.out.println(" ");
        }
        //second outer loop for below rows
        for(int i =n;i>=1;i--){
            //first inner loop for spaces
            for(int j =1;j<=n-i;j++){
                System.out.print(" ");
            }
            //second inner loop for stars //anothr logic no need of thirdninner loop  (2*i)-1;
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            //third inner loop for aside stars
            for(int k=1;k<=i-1;k++){
                System.out.print("*");
            }
            System.out.println(" ");
        }
    
    }

    //another approce for solving the diamond pattern no using of third loop 
    public static void Another_diamond(int n){
        //outer loop 
        for(int i=1;i<=n;i++){
            //first inner loop
            for(int j =1;j<=n-i;j++){
                System.out.print(" ");
            }
            //second inner loop 
            for(int j=1;j<=(2*i)-1;j++){
                System.out.print("*");
            }
            System.out.println(" ");
        }
          for(int i=n;i>=1;i--){
            //first inner loop
            for(int j =1;j<=n-i;j++){
                System.out.print(" ");
            }
            //second inner loop 
            for(int j=1;j<=(2*i)-1;j++){
                System.out.print("*");
            }
            System.out.println(" ");
        }
    }
    public static void main(String args[]){
        //function call 
        // Print_diamond(4);
        Another_diamond(4); //perfect bhai sahab got it 

    }
}