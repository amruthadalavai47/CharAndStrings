public class LeetCode_qn2 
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
        System.out.println("Input:" + input);
        System.out.println("Output:" + input);
    }
    //logic 
    public static boolean ispalindrome(String input)
    {
        //step 1: copy to lower case
        input = input.tiLowerCase();

        //step 2: use string builde and append, dont ise extra string obj for cle
        StringBuilder cleaned = new StringBuilder();

        for(int i=0; i<input.length; i++)
        {
            char currentCharacter = input.CharAt(i);
            if(Character.isLetterOrDigit(currentCharacter))
            {
               cleaned.append(currentCharacter);
            }
        }
        //reverse
        StringBuilder reverseBuilder = new StringBuilder(cleaned);
        
    }
}
