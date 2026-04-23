import java.sql.SQLOutput;
import java.util.Scanner;

public class FactorialOfNumber
{
    public static void main(String[] args) {
        int n;
        int fact=1;
        Scanner obj=new Scanner(System.in);
        System.out.println("Enter the number");
        n=obj.nextInt();
        for(int i=1;i<=n;i++)
        {
           fact=fact*i;
        }
        System.out.println("The factorial of the   number is "+fact);
    }
}
