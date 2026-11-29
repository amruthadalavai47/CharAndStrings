public class Qn_Number10 
{
    public static char[] Capital(char[] arr)
    {
        char first = Character.toUpperCase(arr[0]);
        char last = '\0';

        for(int i=0; i<arr.length; i++)
        {
            if(arr[i] == ' ')
            {
                last = Character.toUpperCase(arr[i+1]);
                break;
            }
        }
        return new char[]{first,last};
    }
    public static void main(String[] args)
    {
        char[] arr = {'r','a','h','u','l',' ','d','r','a','v','i','d'};
        char[] result = Capital(arr);
        System.out.println(java.util.Arrays.toString(result));
    }
}
