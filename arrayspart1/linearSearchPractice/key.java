public class key{
    //function to cehck the element is in the array or not 
    public static int Key_finding(int array[], int key){
        //lop for traversing the arrays elements
        for(int i =0;i<array.length;i++){
            if(array[i]==key){
                return i;
            }
        }
        return -1;
    }
    public static void main(String args[]){
        int array[]={14,7,23,9,5};
        int key= 3;
        //function call
        System.out.println(Key_finding(array, key)); 
    }
}
//tc= 0(n);
//sc= 0(1);