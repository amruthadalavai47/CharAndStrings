public class Qn_Number08 
{
    public static char[] Replace(char[] arr)
    {
        char replace = '_';
        for(int i=0;i<arr.length;i++)
        {
            char ch = arr[i];
            if(ch == ' ')
            {
                arr[i] = replace;
            }
        }
        return arr;
    }
    public static void main(String[] args)
    {
         char[] arr = {'h','i',' ','t','h','e','r','e'};
         char[] result = Replace(arr);
         System.out.println(java.util.Arrays.toString(result));
    }    
}
