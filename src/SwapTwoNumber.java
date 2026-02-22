public class SwapTwoNumber
{
    public static void main(String[] args) {
        int a=10;//a=30
        int b=20;
//        int temp;
       System.out.println("Before Swap value of a= "+a);
      System.out.println("Before Swap value of b= "+b);
//        temp=a;
//        a=b;
//        b=temp;
//        System.out.println("after Swap value of a= "+a);
//        System.out.println("after Swap value of b= "+b);
        a=a+b;//a=30;
        b=a-b;//30-20=10;
        a=a-b;
        System.out.println(a);
        System.out.println(b);
    }
}
