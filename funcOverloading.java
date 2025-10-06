/*Function Overloading means having two or more functions (methods) in the same class with
 the same name but different inputs (parameters).*/
class funcOverloading
{
    void show()
    {
        System.out.println("Hello i'm wasted");
    }
    void Sum(int a)
    {
        System.out.println("the sum is:"+(a+a));
    }
    public static void main(String[] args) 
    {
        funcOverloading obj=new funcOverloading();//indirectly calling class
        obj.show();
        obj.Sum(5);      
    }
}