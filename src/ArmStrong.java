public class ArmStrong
{
    // Armostrong : Sum of cube of its number is called Armstrong number
    // 153= 1*1*1+5*5*5+3*3*3=153
    public static void main(String[] args) {
        int n=153;
        int arm=0;
        int rem;
        int temp=n;
        while(n>0)
        {
            rem=n%10;
            arm=arm+(rem*rem*rem);
            n=n/10;
        }
        if(temp==arm)
        {
            System.out.println("It is a prime armstrong number !");
        }
        else{
            System.out.println("It is not a armstrong number !");
        }
    }
}
