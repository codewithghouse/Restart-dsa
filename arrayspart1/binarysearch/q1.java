public class q1{
    //function to prin the target element using the binary search 
    public static int Binary_search(int array[], int target){
       int start = 0;
       int end = array.length-1;
       
      while (start<=end) {
        int mid=start+(end-start)/2;
        if(array[mid]==target){
            return mid;
        }else if(array[mid]<target){
            start= mid+1;
        }else{
            end= mid-1;
        }
      }
        return -1;
    }


    //time complexity == o(nlogn );
    //space complexity == o(1);
    public static void main(String args[]){
     int array[]={-1, 0, 3, 5, 9, 12};
     int target=12;
     //function call 
    System.err.println( Binary_search(array, target));;
    }
}
