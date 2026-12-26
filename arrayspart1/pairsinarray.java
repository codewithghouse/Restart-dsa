import java.util.*;
public class pairsinarray{
    //function to print the pairs of an array
    public static void  Pairs_array(int array[]){
        int total_pairs=0;
        //outer loop for tracking the current element 
        for(int i = 0 ;i < array.length ; i++){
            int currele= array[i];
          //second loop for makeing the pairs with current element with next element
          for(int j=i+1;j<array.length ;j++){
            System.out.print("("+currele+","+array[j]+")");
            total_pairs++;
          }
          System.out.println();
        }
        System.out.println("the total pairs in the array are = "+total_pairs);
    }

    //function to print the tota number of pairs in the array
    public static void number_ofpairs(int array[]){
        int n = array.length;
        int tp =n*(n-1)/2;
        System.out.println("the total number of pairs in the arrays are = "+tp);
    }
    public static void main(String args[]){
            int array[]={2,4,6,8,10};
              //function call 
            //    Pairs_array(array);
            number_ofpairs(array);

    }
}