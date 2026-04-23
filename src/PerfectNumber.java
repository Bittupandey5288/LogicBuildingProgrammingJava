public class PerfectNumber
{
   // if it is equal to sum of its proper divisor not it self
    // the number which is equal to sum of its devisor is called perfect number
    // input 6=1 2 3 4 5 =1+2+3
    public static void main(String[] args) {
       int sum=0;
        int n=6 ;
        int temp=n;
        for (int i=1;i<n;i++)
        {
            if(n%i==0){
                sum=sum+i;
            }
        }
        if(temp==sum)
        {
            System.out.println("It is a perfect number");
        }
        else {
            System.out.println("It is not a perfect number ");
        }
    }
}
