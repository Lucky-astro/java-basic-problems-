public class countCharOccurance {
public static void main(String [] args){
    String s="java programing java oops";
    int totalcount=s.length();
    int totalcount_AfterRemoving=s.replaceAll("a","" ).length();
    int count=totalcount-totalcount_AfterRemoving;
    System.out.println("number of Elements After removing a is  "+count);
}

}
