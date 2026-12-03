import java.util.*;
public class Problem8{
  public static void main(String args[]){
     Scanner sc = new Scanner(System.in);
     
        System.out.print("Principal: ");
        double p = sc.nextDouble();

        System.out.print("Rate: ");
        double r = sc.nextDouble();

        System.out.print("Time : ");
        double t = sc.nextDouble();

        double amount = p * Math.pow((1 + r / 100), t);
        double ci = amount - p;

        System.out.println("Compound Interest = " + ci);
        System.out.println("Total Amount = " + amount);

      
  }
}