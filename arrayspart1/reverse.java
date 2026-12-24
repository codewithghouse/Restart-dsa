public class reverse{
    //function to make the array reverse
    public static void Reverse_array(int array[]){
        int first=0;
        int last= array.length-1;
        while (first<last) {
              int temp = array[last];
              array[last]= array[first];
              array[first]= temp;
              first++;
              last--;
        }
    }
    public static void main(String args[]){
        int array[]={1,2,3,4,5};
   //function call 
   Reverse_array(array); //jab aap void function banate tab aur ek baar array ku print karna hota hai alag se func call ke baad bhi 
   for(int i =0;i<array.length;i++){
    System.out.println(array[i]);
   }


    }
}