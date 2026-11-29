public class Qn_Number02 
{
    public static int CountOfAppears(char[] arr)
    //public static int CountOfAppears(char[] arr,target)
    {
        int CountAppear = 0;
        for(int i=0; i<arr.length; i++)
        {
            char ch = arr[i];
            if(ch == 'a')
            //if(ch == target)    
            {
                CountAppear++;
            }
        }
        return CountAppear;
    }
    public static void main(String[] args)
    {
        char[] arr = {'b','a','n','a','n','a'};
        int result = CountOfAppears(arr);
        //int result = CountOfAppears(arr,a);
        System.out.println("Count of appear a in a char:" + result);
    }    
}
