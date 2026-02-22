import java.util.Scanner;

public class PrimeNumber {
    public static void main(String[] args) {
        int n;
        int count=0;
        Scanner ob=new Scanner(System.in);
        System.out.println("Enter a number !");
        n=ob.nextInt();
        for(int i=1;i<=n;i++)
        {
            if(n%i==0)
            {
                count=count+1;
            }
        }
        if(count==2)
        {
            System.out.println("It is a prime number ! ");
        }
        else {
            System.out.println("It is not a prime number !");
        }
    }
}
