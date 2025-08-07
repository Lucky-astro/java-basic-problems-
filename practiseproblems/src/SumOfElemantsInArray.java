public class SumOfElemantsInArray {
    public static void main(String [] args) {
        int a[]={3,2,3,4,5,3,3};
        int sum=0;
        //for lopp

        /*for(int i=0;i<=a.length-1;i++){
            sum=sum+a[i];
            
        }

        System.out.println("sum of Elemante in array"+sum);
        }*/
        //enhanced for loop
        for(int value:a){
            sum=sum+value;
        }
        System.out.println("sum of elemants in array ="+sum);
    }
}


