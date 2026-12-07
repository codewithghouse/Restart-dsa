package patternspart2;
public class Hollowractangle{
    //function to print the pattern
    public static void Hollow_pattern(int n , int m ){
        //outer loop for rows
        for(int i =1; i <=n ;i++){
            //inner loop for columns
            for(int j = 1 ; j <= m; j++){
                if(i==1||j==1||i==n||j==m){
                   System.out.print("*");
                }else{
                    System.out.print(" ");
                }
                
            }
            System.out.println(" ");
            
        }
    }
    public static void main(String args[]){
     // declaration of rows and columns
     int n=4 ; //no of rows
     int m =5 ;// no of columns
     //function call
     Hollow_pattern(n, m);

    }
}