import java.util.Scanner;

public class largestofThreeNumbers {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a first number:");
        int a=sc.nextInt();
         System.out.println("enter a second number:");
        int b=sc.nextInt();
         System.out.println("enter a third number:");
        int c=sc.nextInt();
        //logical operators ..
        /*if(a>b && a>c){
            System.out.println(a+" is the largest");
        }
        else if (b>a && b>c){
            System.out.println(b+"  is the largest number");
        }
        else
        {
            System.out.println(c+" is the largest");
        }*/
        //ternary operator in java
        int largest1=a>b?a:b;
       int largest2 =c>largest1?c:largest1;
        System.out.println(largest2+" is the largest number");
    }

}
