public class searchingElementInArray {
public static void main(String[] args) {
    int a[]={12,30,49,50,39,20,77};
    int sear_ele=39;
    boolean flag=true;
    for(int i=0;i<a.length;i++){
        if (sear_ele==a[i])
        {
            System.out.println("Element found at index "+(i+1));
            flag=false;
            break;
        }
    }
        if (flag==true)
        {
        System.out.println("element is not found");
    }
}
}

