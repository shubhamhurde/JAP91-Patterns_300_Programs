public class Problem10{
 public static void main(String[] args){
    //Prints a rhombus (tilted square) made of stars, shifted by spaces.

      int i, j;
      int n = 5;
      //for outer loop to handle number of rows
      for( i=1; i<=n; i++){
        //inner loop print spaces
          for(j=1; j<=n-i; j++){
            System.out.print(" ");
          }      
        //inner loop to print stars
          for(j=1; j<=n; j++ ){
            System.out.print("*");
          }
        //printing new  line for each row
            System.out.println();
      }
  }
}