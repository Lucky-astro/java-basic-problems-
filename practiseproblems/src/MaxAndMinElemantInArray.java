public class MaxAndMinElemantInArray {
public static void main(String[] args) {
    int a[]={20,30,40,27,80};
    int max=a[0];
    for(int i=1;i<a.length;i++){
        if(a[i]>max){
            max=a[i];
        }
        
    }
    System.out.println("maximum element is "+max);
    int min=a[0];
    for(int i=1;i<a.length;i++){
        if(a[i]<min){
            min=a[i];
        }
    }
    System.out.println("Minimum Element in Array :"+min);
    }
}
