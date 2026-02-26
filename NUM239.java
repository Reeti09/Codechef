import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		for(int i=0;i<t;i++){
		    int l=sc.nextInt();
		    int r=sc.nextInt();
		    int c=0;
		    for(int j=l;j<=r;j++){
		        if(j==2 || j==3|| j==9|| j%10==2 || j%10==3 || j%10==9){
		            c++;
		        }
		    }
		    System.out.println(c);
		}

	}
}