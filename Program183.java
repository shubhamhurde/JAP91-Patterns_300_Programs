public class Program183
{
   public static void main(String[] args)
   {
      int a = 10;
      int b = 20;
      int c = 30; 
      int d = 40;

      if(a>b)
            if(a>c)
                  if(a>d)
                        System.out.println("a is bigger");
                  else
                        System.out.println("d is bigger");
            else
                if(c>d)
                       System.out.println("c is bigger");
                else
                       System.out.println("a is bigger");
      else
          if(b>c)
                 if(b>d)
                        System.out.println("b is bigger");
                 else
                        System.out.println("d is bigger");
          else
              if(c>d)
                     System.out.println("c is bigger");
              else
                     System.out.println("d is bigger");
               
   }
}