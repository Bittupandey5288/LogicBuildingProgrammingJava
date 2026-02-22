public class LargestNumberArray
{
    public static void main(String[] args) {
        int arr[]={12,13,70,34,9};
        int max=arr[0];//12
        for(int i=1;i<arr.length;i++)
        {
            if(arr[i]>max)
            {
                max=arr[i];
            }
        }
        System.out.println("Maximum number in arry="+max);
    }
}
