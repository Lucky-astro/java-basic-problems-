public class MissingNumberInArray {
public static void main(String[] args) {
    int a[]={1,2,3,4,5,7,8,9,10};
    int sum1=0;
    for(int i=0;i<a.length;i++){
        sum1=sum1+a[i];

    }
    System.out.println("Sum of elements in array :"+sum1);

    int sum2=0;
    for(int i=1;i<=10;i++){
        sum2=sum2+i;
    }
    System.out.println("Sum of rane from 1 to 5 :"+sum2);
    System.out.println("Missing number in array :"+(sum2-sum1));
}
}
