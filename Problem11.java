public class Problem11{
  public  static void main(String[]  args){
     //Prints a diamond shape made of stars.
     int i,j;
     int n = 5;
     
     //loop for upper part
     for(i=1; i<=n; i++){
        //loop for print spaces
        for(j=1; j<=n-i; j++){
          System.out.print(" ");
        }
        //loop for print upper star
        for(j=1; j<=2*i-1; j++){
          System.out.print("*");
        }
       System.out.println();
     }
      //loop for inner part
     for(i=n-1; i>=1; i--){
        //loop for print inner spaces
        for(j=1; j<=n-i; j++){
          System.out.print(" ");
        }
        //loop for print inner star
        for(j=1; j<=2*i-1; j++){
          System.out.print("*");
        }
       System.out.println();
     }
  }
}