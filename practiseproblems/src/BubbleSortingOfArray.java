import java.util.Arrays;

public class BubbleSortingOfArray {
public static void main(String [] args) {
    
    
    int a[]={1,3,4,9,2,5};
    System.out.println("Arrays before Swapping "+Arrays.toString(a));
    int n=a.length;
    for(int i=0;i<n-1;i++){
        for(int j=0;j<n-1;j++){
            if (a[j]>a[j+1]);
            {
                int tem=a[j];
                a[j]=a[j+1];
                a[j+1]=tem;
            }
        }
    }
    System.out.println("Arrays after swapping the elements"+Arrays.toString(a));
}
}
