public class Problem9{
  public static void main(String args[]){
    //This program prints a square where the border is filled with stars (*), and the inside is hollow (filled with spaces).
    
    int i,j;
    int n = 5;

    //for  rows
    for(i=0; i<n; i++){
      //for column
      for(j=0; j<n; j++){
        if(i==0 || j==0 || i==n-1 || j==n-1){
          System.out.print("*");
        }else{
          System.out.print(" ");
             }
      }
         System.out.println();
    }
  }
}