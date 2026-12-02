package functions;
public class passbyvalue{
//function to understand the pass by value 
public static int PassValue(int a ){
        a = 20;
       return a;

}
    public static void main(String[] args) {
        int a = 10;
        System.out.println("here is the original value of A"+"="+ a);
        //function call ..passing the copy of a var in the form of actual parameter
        PassValue(a);
        System.out.println("this is the copy value of A"+"="+PassValue(a));
   
    }
}