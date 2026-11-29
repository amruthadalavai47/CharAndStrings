package LeetCode_qns.java;
//problem 125
//Approch 3 
// 2 pointer because only traversal is required

public class LeetCode_Approch3 
{
    public static void main(String[] args)
    {
        testPalindrome ("Madam");
        testPalindrome ("madam");
        testPalindrome ("12321");
        testPalindrome ("hello");
        testPalindrome ("A man,a plan, a canal: panama");
        testPalindrome ("race a car");
        testPalindrome ("A1@1a");
    }

    public static void testPalindrome(String input)
    {
        boolean answer = isPalindrome(input);
        System.out.println("Input:"+ input);
        System.out.println("Output:"+ output);

    }
    public static IsPalindrome(String input)
    {
        input = input.toLowerCase();

        int left = 0;
        int right = input.length() -1;

        while(left < right)
        {
            //ignore special character
            while(left < right && !Character.isLetterOrDigit(input.charAt(left)))
            {
                left++;
            }
            while(left < right && !Character.isLetterOrDigit(input.charAt(right)))
            {
                right--;
            }
            //compare character
        if(input.charAt(left) != (input.charAt(right)))
        {
            return false;
        }
        //move both
        left++;
        right--;
        }
        return true;
        
        
    }
    
}
