public class Qn_Number05 
{
    public static char[] FirstAndLast(char[] arr)
    {
        //char[] arr = new char[arr.length];
        char First = arr[0];
        char Last = arr[arr.length-1];

        return new char[]{First,Last};
    }
    public static void main(String[] args)
    {
        char[] arr = {'m','a','n','g','o'};
        char[] result = FirstAndLast(arr);
        System.out.println(java.util.Arrays.toString(result));
    }    
}
