
interface animal{
    void bark();
    int cal = 200;

}
class dog implements animal{

    public void bark()
    {
        System.out.println(cal);
    }
}
public class check
{
    int age =23;
    public void m1()
    {
        System.out.println("Hello i am method 1");
        System.out.println("My age is "+ age);
    }
    public static void main(String[] args) {
        check obj=new check();
        obj.m1();
        animal a=new dog();
        a.bark();
    }

}
