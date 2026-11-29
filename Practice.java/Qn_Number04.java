public class Qn_Number04 
{
    public static boolean Digit(char[] arr)
    {
        for(int i=0; i<arr.length;i++)
        {
            char ch = arr[i];
            if(ch >= '0' && ch <= '9')
            {
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args)
    {
       char[] arr = {'p','a','s','s','1'};
       boolean result = Digit(arr);
       System.out.println("digit in the char:" + result);
    }    
}
