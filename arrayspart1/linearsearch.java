public class linearsearch{

    //function to implement the linearsearch on an array
    public static int Linear_search(int array[] , int key){
        //loop for traversing the array one by one 
     for(int i=0;i<array.length;i++){
        if(array[i]==key){
            return i;
        }
     }
     return -1;

    }
 public static void main(String args[]){
int array[]={1,2,3,4,5,6};
int key = 1;
//function call 
System.out.println("the index value of a element is "+"= "+Linear_search(array , key));
 }
}