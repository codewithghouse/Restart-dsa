public class key{
    //function to find the elemenet in the array through binary search 
    public static int finding(int array[],int key){
        int start=0; 
        int end = array.length-1;
        while (start<=end) {
            int mid= start +(end -start)/2; //middle element formula 
            if(array[mid]==key){
                return mid;
            }
            else if(array[mid]<key){
                start =mid+1;
            }else{
                end = mid-1;
            }
            
        }
        return -1;
    }
    public static  void main(String args[]){
        int array[]={2, 6, 12, 18, 25, 31};
        int key =18;
        //function call
        System.out.println(finding(array, key)); 
    }
}