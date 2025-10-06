import java.util.*;
class Specialno
{
    public static void main(String[]arg)
    {
     Scanner sc=new Scanner(System.in);
     char choice;
     do {
     System.out.println("enter a number");
     int num=sc.nextInt();
     int original=num;
     int sum=0;
     while(num>0)
     {
        int temp=num%10;
        int fact=1;
        for(int i=1;i<=temp;i++)
        {
            fact*=i;
        }
        sum+=fact;
        num/=10;
    
     }
     if(sum==original)
     {
        System.out.println(original+"is a special no");
     }
     else
     {
        System.out.println(original+"is not a special no ");
     }
     System.out.println("Do you want to continue------ Press y/Y for yes and n/N for no");
     choice=sc.next().charAt(0);
    }
    while(choice=='y'||choice=='Y');
     sc.close();

    }
}
