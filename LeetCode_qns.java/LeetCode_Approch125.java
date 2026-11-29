//problem : Leetcode 125 --- valid palindrome
//Approch 1: Reverse String
//Class used : String Builder
//Reason : Less objects and there is direct method to reverse in String Builder : 
//Time complexity :O(n)
//Space complexity : O(n)


public class IsPalalindromeApproch1_125 
{
    boolean answer = isPalindrome(input);//yes or no

    System.out.println("Input" + input);//madam
    System.out.println("output" + result);

    public static boolean isPalindrome(String input)//madam
    {
        //step 1 --- convert everything to lowercase
        input = input.toLowerCase();

        //step 2 --- keep only letters and digits
        //ignore-spaces.commas,full stope,colon etc..

       /*  String cleaned = "A";//every time new obj is creating 
        String cleaned = "Am";*/
        String cleaned = "A";

        for(int i=0; i<input.length(); i++)
        {
            char currentcharacter = input.charAt();//A

            if(Charcter.isLetterOrDigit(currentcharacter));//character is class that
            {
                cleaned = cleaned + currentcharacter;//cleaned = "A"
            }
        }
        //reverse 
        StringBuilder builder = new StringBuilder(cleaned);
        String reversed= builder.reverse().toString();

        //compare
        return cleaned.equals(reversed);

    }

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
}
