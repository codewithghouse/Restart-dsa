package functions;
public class Bintodec{
    //function to calculate the binary to decimal number

    public static void Bintodecimal(int bin){
        int mynumber= bin;
        int power =0;
        int dec =0;
        while(bin > 0){
            int lastdigit = bin %10;
            dec = dec +(lastdigit*(int)Math.pow(2,power));
            power++;
            bin = bin/10;
        }
        System.out.println("the bianry of "+ " "+ mynumber+"= "+ dec);

    }
    public static void main(String args[]){
      int bin = 10;
      Bintodecimal(bin);
    }
}