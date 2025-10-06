import java.util.*;
class Loopdemo
{
    public static void main(String[]k)
    {
        System.out.println("enter the number");
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        for(int i=100;i>=90;i--)
        {
            System.out.println(num);
        }
         sc.close(); 
    }
}
