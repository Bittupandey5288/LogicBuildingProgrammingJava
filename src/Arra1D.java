import java.util.Scanner;

public class Arra1D
{
    public static void main(String[] args) {
        int a[]=new int[5];
        int sum=0;
        Scanner obj=new Scanner(System.in);
        System.out.println("Enter Array Element one by one ");
        for(int i=0;i<a.length;i++)
        {
            a[i]=obj.nextInt();
        }
        System.out.println("See the Array of element given below !");
        for(int i=0;i<a.length;i++)
        {
            if(a[i]%2==0)
            {
                System.out.println("All Even number are"+a[i]);
                sum=sum+a[i];
            }

        }
        System.out.println("SUm of all Even number in Array is "+sum);

    }
}
