public class Qn_Number09 
{
    public static int SeperatedWords(char[] arr)
    {
        int CountWords = 0;
        for(int i=0; i<arr.length; i++)
        {
            char ch = arr[i];
            if(ch == ' ')
            {
                CountWords++;
            }
        }
        return CountWords+1;
    }
    public static void main(String[] args) 
    {
        char[] arr = {'I',' ','l','o','v','e',' ','J','a','v','a'};
        int result = SeperatedWords(arr);
        System.out.println(result);
    }    
}
