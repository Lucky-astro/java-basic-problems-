public class evenOddfromArray {
public static void main(String[] args) {
    int a[]={1,2,3,4,5,6,7};
    //Extracting even numbers from array
    /*System.out.println("Even numbers in array are:");
    for (int i=0;i<a.length;i++){
        if(a[i]%2==0)
        System.out.println(a[i]);
        }
         System.out.println("Odd  numbers in array are:");
    for (int i=0;i<a.length;i++){
        if(a[i]%2!=0)
        System.out.println(a[i]);
        }*/


     //Enhanced for loop
     System.out.println("Even numbers in array are:");
     for(int x:a){
        if(x%2==0)
        System.out.println(x);
     }
     System.out.println("Odd  numbers in array are:");
     for(int x:a)
     {
        if(x%2!=0)
        System.out.println(x);
     }
     


        
    }
}

