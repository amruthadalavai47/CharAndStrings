public class Qn_Number03 
{
    public static char[] UpperCase(char[] arr)
    {
        for(int i=0;i<arr.length; i++)
        {
           char ch = arr[i];
           arr[i] = Character.toUpperCase(ch);
        }
        return arr;
    }
   public static void main(String[] args)
   {
      char[] arr = {'c','o','d','e'};
      char[] result = UpperCase(arr);
      System.out.println(java.util.Arrays.toString(result));
   }    
}
