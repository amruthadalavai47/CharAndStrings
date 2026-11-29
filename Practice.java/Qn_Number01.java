public class Qn_Number01 
{
    public static int[] CountVowelsConsonents(char[] arr)
    {
        //char[] arr = {'a','p','p','l','e'};
        int CountVowels = 0;
        int CountConsonents = 0;

        for(int i=0;i<arr.length; i++)
        {
            char ch = arr[i];
            if(ch == 'a' || ch == 'e'|| ch == 'i' || ch == 'o'|| ch == 'u')
            {
                CountVowels++;
            }
            else 
            {
                CountConsonents++;
            }
        }
        return new int[]{CountVowels,CountConsonents};
    }   
    
    public static void main(String[] args)
    {
        char[] arr = {'a','p','p','l','e'};
        int[] result = CountVowelsConsonents(arr);
        System.out.println(java.util.Arrays.toString(result));
    }
}
