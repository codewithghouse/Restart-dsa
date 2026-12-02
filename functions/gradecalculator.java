package functions;

import java.util.Scanner;

public class gradecalculator {
    //function to calculate the grade
    //here the parameters are int grade 
    public static int PrintGrade(int grade){
        if(grade >= 90 && grade<=100){
            System.out.println("the grade of a student is A");
        }else if(grade >=75 && grade<=89){
            System.out.println("the grade of a student is B");
        }else if(grade >=50 && grade<=74){
            System.out.println("the grade of a student is C");
        }else if(grade >=35 && grade<=49){
            System.out.println("the grade of a student is D");
        }else if(grade >=0 && grade<=34){
            System.out.println("the grade of a student is F");
        }else{
            System.out.println("enter the proper value");
        }
        return grade;
    }

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the grade value");
        int grade = sc.nextInt();
        //function call
        //here the values are going during the function call is called arguement 
PrintGrade(grade);

    }
}
