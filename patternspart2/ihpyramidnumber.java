package patternspart2;
//ek hee varaible n ku leke kar saktu main not imp about taking the m 
public class Inpyramidnumber{
    //function to print the inverted half pyramid pattern with numbers
    public static void Print_ihpyramid(int n){
        //outer loop for rows
        for(int i =1;i<=n;i++){
            //inner loop for columns logic
            for(int j=1;j<=n-i+1;j++){
                System.out.print(j);//alhamdulillah again khudse kara main 
                //yahan pe ham ye dhekre ki j kaha tak print hora wahan tak usku hee sout me print karre ham thats it 
                //j=1 j<=m-i+1 == 5-1+1 == 5 then first time me j 1 se 5 tak print hoga then 4 3 2 1 aise hee same to same me 
            }
            System.out.println("");
        }
    }
    public static void main(String[] args) {
        Print_ihpyramid(5);
    }
}