package patternspart2;
public class Floydtriangle{

    //function to print the floyd triangle 
    public static void Print_Floyd(int n , int m){
        int counter=1;
        //outer loop for printing the rows
        for(int i=1;i<=n;i++){
            // innr loop 
            for(int j=1;j<=i;j++){
                System.out.print(counter+" ");
                counter++;
            }

            System.out.println(" ");
            
        }
    }
    public static void main(String args[]){
           //function call 
           Print_Floyd(5, 5);
    }
}