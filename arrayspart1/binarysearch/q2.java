public class q2{
    //functon to implemenet the binary search to find the search inser position
    public static int Search_position(int array[], int target){
        int start=0;
        int end = array.length-1;
        while(start<=end){           
           int mid=start+(end-start)/2;
           if(array[mid]==target){
            return mid;
           }else if(array[mid]<target){
            start= mid+1;
           }else{
            end= mid-1;
           }
        }
       return start;
    }
    public static void  main(String args[]){
        int array[]={1,3,5,6};
        int target=7;
        //function call 
        System.out.println(Search_position(array, target));;
    }
}