import java.util.Arrays;

public class sortingelementsinbuiltinmethod {
    public static void main (String [] args){
        int a[]={10,40,29,50,34};
        System.out.println("Arrays before sorting "+Arrays.toString(a));
        //Arrays.parallelSort(a);
       // System.out.println("Arrays After sorting"+Arrays.toString(a));

       //Apporach 2
       Arrays.sort(a);
       System.out.println("Arrays After sorting"+Arrays.toString(a));

       //Apporach 3
       Arrays.sort(a);
       System.out.println("Arrays After sorting"+Arrays.toString(a));

    }

}
