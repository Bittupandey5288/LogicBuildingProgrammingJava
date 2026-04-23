import java.util.Scanner;

public class logic
{
    public static void main(String[] args) {
        int n;
        int count=0;
        System.out.println("Enter a number");
        Scanner obj=new Scanner(System.in);
        n=obj.nextInt();
        //int temp2=n;
//        int fact=1;
//        for(int i=1;i<=n;i++)
//        {
//            fact =fact*i;
//        }
//       System.out.println("Factorial of the number is ="+fact);

        // sum of digit
//        int rem;
//        int sum=0;
//        int rev=0;
//        int temp=n;
//        int sum2=0;
//        while (n>0)
//        {
//            rem=n%10;
//            sum=sum+rem;
//            sum2= (rem*rem*rem)+sum2;
//            rev=(rev*10)+rem;
//            n=n/10;
//        }
//        System.out.println("sum of digit "+sum);
//        System.out.println("reverse of the number"+rev);
//        if(temp==n)
//        {
//            System.out.println("It is a palindrome number ");
//        }
//        else{
//            System.out.println("It is not a palindrome number ");
//        }
//        if(temp==sum2)
//        {
//            System.out.println("It is a armstrong number !");
//        }
//         else {
//            System.out.println("It is not a armstrong number !");
//        }

        // Write a program to check the number is prime or not
        for(int i=1;i<=n;i++)
        {
            if(n%i==0)
            {
              count=(count+1);
            }
        }
        if(count==2)
        {
            System.out.println("It is a prime number !");
        }
        else {
            System.out.println("It is not a prime number");
        }
    }

}
