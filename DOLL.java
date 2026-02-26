import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        Scanner sc = new Scanner(System.in);
        // Check if there is an integer to avoid errors on empty input
        if (sc.hasNextInt()) {
            int t = sc.nextInt();
            
            while (t-- > 0) {
                int n = sc.nextInt(); // Number of players between them
                int k = sc.nextInt(); // Height of Gi-Hun and Ali
                
                int count = 0;
                for (int i = 0; i < n; i++) {
                    int h = sc.nextInt();
                    // If the player is taller than the line of sight, they must be shot
                    if (h > k) {
                        count++;
                    }
                }
                System.out.println(count);
            }
        }
        sc.close();
    }
}