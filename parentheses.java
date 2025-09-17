public class parentheses
{
    public static void main(String args[])
    {
        int L=0;
        int R=0;
        int index=0;
        String s="(())(()())";
        String ans="";
        for(int i=0;i<s.length();i++)
        {
        if(s.charAt(i)=='(')
        {
            L++;
        }
        else if(s.charAt(i)==')')
        {
            R++;
        }
        if(L==R)
        {
            ans +=s.substring(index+1,i);
            index=i+1;
        }
        }
        System.out.println(ans);
    }
}