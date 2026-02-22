public class SecondLargetsArray
{
    public static void main(String[] args) {
        int a[]={12,10,17,15,15,10};
        int first=a[0];
        int second=a[0];
        for(int i=1;i<a.length;i++)
        {
            if(a[i]>first)//15>14
            {
                second=first; //second=13
                first=a[i];//14
            }
            else if(a[i]>second)
            {
                second=a[i];
            }

        }
        System.out.println("Second largest number in the the array is ="+second);
    }
}
