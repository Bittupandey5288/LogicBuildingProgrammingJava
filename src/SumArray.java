public class SumArray
{
    public static void main(String[] args) {
        int a[]={1,2,4};
        int sum=0;
        for(int i=0;i<a.length;i++)
        {
            sum=sum+a[i];
        }
        System.out.println("Sum of Array element is "+sum);
    }
}
