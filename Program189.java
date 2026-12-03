public class Program189
{
    public static void main(String[] args) 
    {
        int n = 5;
        char ch = 1;

        for (int i = 1; i <= n; i++) 
        {
            for (int j = 1; j <= n; j++) 
            {
                if (i % 2 != 0) 
                {
                    System.out.print(1);
                } else {
                    System.out.print((char)(64+ch));
                }
            }

            if (i % 2 == 0) 
            {
                ch++; 
            }

            System.out.println();
        }
    }
}