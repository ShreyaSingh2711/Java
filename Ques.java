/*  WAP to accept two numbers p and q and print all the prime numbers between them */
import java.util.*;
class Ques
{
    public static void main(String[]arg)
    {
     Scanner sc=new Scanner(System.in);
     System.out.println("enter starting point");
     int start=sc.nextInt();
     System.out.println("enter ending point");
     int end=sc.nextInt();
     System.out.println("prime numbers between " + start+ " and " + end + ":");
     for(int i=start;i<=end;i++)
     {
        int c=0;
        for(int j=2;j<i;j++)
        {
        if(i%j==0){
        c++;
        }
     }
     if(c==0)
    System.out.println(i);
     
    
    }
     sc.close(); 
}

}