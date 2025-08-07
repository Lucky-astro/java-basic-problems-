public class removeWhiteSpaces {
public static void main(String[] args) {
    String s="java     programi  ng  seleni  um automa  tio  n";
    System.out.println("before removing the white spaces "+ s);
    s=s.replaceAll("\\s","");
    System.out.println(s);
}
}
