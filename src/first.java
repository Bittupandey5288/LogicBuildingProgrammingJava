import java.util.Scanner;

public class first
{
    public void add(int a,int b)
    {
        System.out.println("Add of "+(a+b));
    }
    public void add(int a, int b,int c)
    {
        System.out.println("hello i am class A Method "+(a+b+c));
    }
    public static void main(String[] args) {
        int x;
        Scanner o=new Scanner(System.in);
        x=o.nextInt();
        System.out.println(x);
        first obj=new first();
        obj.add(1,2);
        obj.add(1,2,3);

    }

    }
