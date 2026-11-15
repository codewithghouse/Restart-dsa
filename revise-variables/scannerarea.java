import java.util.Scanner;
public class scannerarea {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the value of a radius");
        float r = sc.nextFloat();
        float area = 3.14f*r*r;
        System.out.println(area);

    }
}
