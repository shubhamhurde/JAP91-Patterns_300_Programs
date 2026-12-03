import java.util.*;
public class Problem7{
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    
   System.out.println("Principle");
   int p = sc.nextInt();

   System.out.println("Rate of interest");
   int r = sc.nextInt();

   System.out.println("Time");
   int t = sc.nextInt();

   int SI = (p*r*t)/100;

   System.out.println("Simple interest is :"+SI);
  }
}