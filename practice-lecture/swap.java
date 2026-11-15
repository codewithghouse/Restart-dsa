class Swap{
    public static int swapnumber(int a , int b){
            a= a+b-a;
            b=b+a-b;
            return 0 ;
        }
    public static void main(String args[]){
        int a=10;
        int b=9;
        
        swapnumber(a,b);
        System.out.println(swapnumber(a, b));
    }
}