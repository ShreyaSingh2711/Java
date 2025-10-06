import java.util.*;
class Prime
{
    public static void main(String[]arg)
    {
     Scanner sc=new Scanner(System.in);
     System.out.println("enter a number");
     int num=sc.nextInt();
     int c=0;
     for(int i=2;i<num;i++)
     {
        if(num%i==0)
        c++;
     }
     if(c==0)
     {
        System.out.println(num+"it is prime number");
     }
     else{
        System.out.println(num+"is a composite number");
     }


      sc.close(); 
    }
}
