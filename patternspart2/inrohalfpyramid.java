package patternspart2;
public class Inrohalfpyramid{
    //function to print the in ro half pyramid
    public static void Print_irhp(int n , int m){
        //outer loop
        for(int i=1;i<=n;i++){
            //inner loop spaces
            for(int j =1; j<=n-i;j++){// yahan tak main sahi kara alhamdulillah 
                System.out.print(" ");
            }
            //inner loop for stars
            for(int k =1;k<=i;k++){//yahan tak bhi aya main sahi se but k++ karne ka i++ kardiya 😂
                System.out.print("*");
            }
           
            
            System.out.println(" ");
        }

    }
    public static void main(String[] args) {
        //function call 
       Print_irhp(4, 4);
    }
}