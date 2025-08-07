public class sumofDigits {
public static void main(String [] args){
    int num=1234;
    int sum=0;
    while(num>0){
        
        sum=sum+num%10;
        num=num/10;
    }
    System.out.println("the sum of the give numbers is :"+sum);
}
}
