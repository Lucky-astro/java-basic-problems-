import java.util.HashSet;

public class FindingDuplicateElementsInArray {
public static void main(String[] args){

    
    String arr[]={"java","c","c++","python","DSA",};


     /*boolean flag=false;
    for(int i=0;i<arr.length;i++){
        for(int j=i+1;j<arr.length;j++){
            if(arr[i]==arr[j]){
                System.out.println("Found duplicateElement:"+arr[i]);
            }*/
            //Apporach 2:Hashset

        HashSet <String>langs=new HashSet();
       /*  System.out.println(langs.add("java"));
        System.out.println(langs.add("c"));
        System.out.println(langs.add("c++"));
        System.out.println(langs.add("java"));*/


        boolean flag=false;
        for(String l:arr){
        if(langs.add(l)==false){
            System.out.println("Duplicate element found:"+l);
            flag=true;
        }
        
    }

        if(flag==false){
        System.out.println("No duplicate element found");
    }
}
}



