

public class GenerateRandomNumbersAndStrings {
public static void main(String []Args){
    //Aporach 1:using random 
    /*Random rand=new Random();
    int rand_number=rand.nextInt(1000);
    System.out.println(rand_number);
    double rand_dbl=rand.nextDouble();
    System.out.println(rand_dbl);*/
    //Aproach 2: math.random()
   // System.out.println(Math.random());
    String randNum=RandomStringUtils.randomNumeric(15);
    System.out.println(randNum);

    String randStr=RandomStringUtils.randomAlphabetic(10);
    System.out.println(randStr);

}
}
