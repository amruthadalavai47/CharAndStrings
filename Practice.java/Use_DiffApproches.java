public class Use_DiffApproches 
{
    public static void main(String[] args)
    {
        //Approch 1
        System.out.println("\n Approch:1");
        String result = ReverseString("JAVA");
        System.out.println(result);

        //Approch 2
        System.out.println("\n Approch:2");
        Reverse("JAVA");
        System.out.println(Reverse("JAVA"));

        //Approch 3
        System.out.println("Approch 3");
        String result3 = ReverseTwoPointer("JAVA");
        System.out.println(result3);
    }

    //Approch : 1 for reverse string
    public static String ReverseString(String str)
    {
        String reverse = "";

        for(int i=str.length()-1; i>=0; i--)
        {
            reverse = reverse + str.charAt(i);
        }
        return reverse;
    }

    //Approch 2 using String Builder
    public static String Reverse(String str)
    {
        StringBuilder sb = new StringBuilder(str);
        sb.reverse();
        //System.out.println();
        return sb.toString();
    }

    //Approch 3 using char Array
    public static String ReverseTwoPointer(String str)
    {
        char[] arr = str.toCharArray();
        int left = 0;
        int right = arr.length-1;

        while(left < right)
        {
            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
        return new String(arr);
    }
}
