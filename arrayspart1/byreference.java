//yahan pe ham dhekne wale hai ke java me array reference category ke ander ata hai and ye kaam kaise karta ahi ye dhekne wale hai 
//small func me chnages reflect into the main function

public class byreference{
    //function to update the elements of an array
    public static void Updatearray(int marks[]){
        //loop for traversing the each element of an array
        for(int i=0 ;i<marks.length;i++){
            marks[i]= marks[i]+2;
        }
    }
    public static void main(String args[]){
        int marks[]={97,98,99};
        //function call
        Updatearray(marks);
        //loop for printing the update values of an array
        for(int i =0;i<marks.length;i++){
            System.out.print(marks[i]+" ");
        }
        System.out.println("");
    }
}