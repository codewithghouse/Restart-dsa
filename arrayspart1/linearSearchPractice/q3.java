// Q3. Last baar kahan aaya? 🟡

// lastIndex(arr, target) likho jo target ka aakhri index de. Na mile to -1.

// arr = {5, 2, 7, 2, 9}, target = 2   →  3
// arr = {5, 2, 7, 2, 9}, target = 4   →  -1

// Hint: loop ko ulta chalao (last se first ki taraf).

public class q3 {
    //function to print the element occur at last index 
    //yani array me element kitne baar aya like index 0 3 6 then last index print karnahai jo hai 6
    public static void lastIndex(int array[],int target){
        boolean found =false;
        //loop for traversing the each element of an array
        for(int i=array.length-1;i>=0;i--){
            if(array[i]==target){
                System.out.println(i);
                found = true;          // 👈 sirf ye line add ki
                break;
            }
        }
        if(found== false){
            System.out.println(-1);
        }
    }
    public static void main(String args[]){
        int array[]={5,2,7,2,9};
        int target=4;
        //function call 
        lastIndex(array, target);

    }
}