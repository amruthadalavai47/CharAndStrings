public class Qn_Number06 
{
    public static int CapitalLetters(char[] arr)
    {
        char CountCapital = 0; 
        for(int i=0; i<arr.length; i++)
        {
            char ch = arr[i];
            if(ch >= 'A' && ch <= 'Z')
            {
                CountCapital++;
            }
        }
        return CountCapital;
    }
    public static void main(String[] args)
    {
        char[] arr = {'I','n','d','i','a','N','o','1'};
        //char[] arr = {'A', 'b', 'Z', '7', 'M'};
        int result = CapitalLetters(arr);
        System.out.println("the total capital letters in tha char:" + result);
    }    
}
