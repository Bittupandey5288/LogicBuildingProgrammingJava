public class PalidromeNumber
{
    public static void main(String[] args) {
        int rem;
        int reverse=0;
        int n=121;
        int temp=n;
        while(n>0)
        {
           rem=n%10;
           reverse=(reverse*10)+rem;
           n=n/10;

        }
        System.out.println("The reverse of number is ="+reverse);
       if(temp==reverse)
       {
           System.out.println("It is a plindrome number ");
       }
       else {
           System.out.println("It is not not a plindrome number !");
       }
    }
}
