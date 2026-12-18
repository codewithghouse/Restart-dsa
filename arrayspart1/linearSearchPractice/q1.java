
//Q1. Number hai ya nahi? 🟢

// isPresent(arr, target) likho jo true ya false return kare.

// arr = {4, 8, 2, 9}, target = 2   →  true
// arr = {4, 8, 2, 9}, target = 5   →  false
public class q1 {
    //function to print the target value based on boolean format 
    public static boolean isPresent(int array[] , int target){
        //loop for traversing the elements
        for(int i=0;i<array.length;i++){
            if(array[i]==target){
                return true;
            }
        }
        return  false;
    }
    public static void main(String args[]){
        int array[]={4,8,2,9};
        int target =5;
        //function call 
        System.out.println(isPresent(array, target));
    }
}
