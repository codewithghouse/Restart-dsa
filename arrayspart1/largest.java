import java.util.*;
public class largest{
    //function to print the largest in the array
    public static int Largest_array(int array[] , int max){
     //loop for traversing the every element in the array
     for(int i =0;i<array.length;i++){
        int currelement= array[i];
        if(max < currelement){
            //agar max value current value se choti hai then max value current vlue banjati 
            max = currelement;
        }
     }
     return max;
    }
    public static void main(String argsp[]){
        int max = Integer.MIN_VALUE;
        int array[]={1,2,6,3,5};
        //function call 
        System.out.print(Largest_array(array, max));


    }
}