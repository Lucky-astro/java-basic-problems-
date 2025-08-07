import java.util.Arrays;

public class binarrySearch {
public static void main(String[] args)
{
    int a[]={1,2,3,4,5,6,7,8,9,10};
    
   /*  boolean flag=false;
    int key=11;
    int l=0;
    int h=a.length-1;

    while(l<=h)
    {
        int m=(l+h)/2;

        if(a[m]==key)
        {
            System.out.println("Element is present at index "+m);
            flag=true;
            break;
        }
        if(a[m]<key)
        {
            l=m+1;
        }
        if(a[m]>key)
        {
            h=m-1;
        }
    }
    if(flag==false)
    {
        System.out.println("Element is not found");
    }*/
    //Apporach 2:Arrays.binarySearch
    System.out.println(Arrays.binarySearch(a,11));
}
}
