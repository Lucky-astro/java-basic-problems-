public class removingJunk {
public static void main (String[] args){
    String s="!@#$%^^&**  lucy  123567890";
    String s1="!#$%%^&*()!%^&* testing removing junk in java";
    s=s.replaceAll("[^a-zA-Z0-9]", "");

    System.out.println(s);

    s1=s1.replaceAll("[^a-zA-Z0-9]", "");
    System.out.println(s1);


}
}
