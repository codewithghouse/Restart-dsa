// Q2. Kitni baar aaya? 🟢

// countOccurrences(arr, target) likho jo bataye ki target array me kitni baar hai.

// arr = {3, 1, 3, 5, 3}, target = 3   →  3
// arr = {3, 1, 3, 5, 3}, target = 7   →  0

public class q2 {
    //function to count the element how many time occured in the array
    public static int countOccurrences(int array[], int target){
        //loop for traversing the each element in the array
       int counter =0;
        for(int i=0;i<array.length;i++){
            if(array[i]==target){
                counter++;

            }
        }
        return counter;
    }
    public static void main(String args[]){
        int array[]={3, 1, 3, 5, 3};
        int target=5;

        //function call
        System.out.print(countOccurrences(array, target));
    }
    
}
