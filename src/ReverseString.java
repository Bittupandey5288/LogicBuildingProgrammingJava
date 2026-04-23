public class ReverseString
{
    public static void main(String[] args) {
        int a[]=new int[5]; //  declaration and creation
        int b[]={12,2,4}; // declaration creation and initilazation

//        String s="Bittu";
//       // System.out.println(s.charAt(1));
//        //System.out.println(s.length());
//        String value="";
//        for(int i=s.length()-1;i>=0;i--)
//        {
//            value=value+s.charAt(i);
//        }
//        System.out.println(value);

        String s="Vikash";
        System.out.println(s.subSequence(0,4));
        s.concat("kumar");
        System.out.println(s);
        StringBuffer sb=new StringBuffer("Anil");
        sb.append("jain");
        System.out.println(sb);

    }
}
interface A
{
    public static final int a=12;
    abstract public void m1();
}

