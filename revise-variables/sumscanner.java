import java.util.Scanner;

public  class sumscanner{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the  value of a : ");
        int a = sc.nextInt();
        System.out.println("enter the number of b");
        int b = sc.nextInt();
        int sum = a+b;
        System.out.println("the value of a and b "+sum);
    }
}

