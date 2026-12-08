package patternspart2;
public class Zeroone{
    //function to print the 01 triangle 
    public static void Print_ZeroOne(int n){
        //outer loop for printing the rows
        for(int i=1;i<=n;i++){
            //inner loop for coloumns
            //galti yahan pe ji j++ karne ka main i++ leru tha my mistake and i found it alhamdulillah 
            for(int j=1;j<=i;j++){
                if((i+j) % 2 == 0){
                    System.out.print("1");
                }else{
                    System.out.print("0");
                }
            }
            System.out.println(" ");
        }
    }
    public static void main(String args[]){
    //function call
    Print_ZeroOne(5);
    }
}