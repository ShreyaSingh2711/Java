class Constructordemo 
{
    int a ,b,c;
    String name;
    Constructordemo()
    {
a=10;b=20;c=30;
name="shreya";
System.out.println("hello i am constuctor");
    }
void sum() 
{
    System.out.println("the sum is:"+(a+b+c));
} 
void show()
{
    System.out.println("my name is:"+name);
} 
public static void main(String[]args) 
{
    Constructordemo obj=new Constructordemo();
    obj.sum();
    obj.show();
}
}
