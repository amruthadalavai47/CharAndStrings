
import java.util.Scanner;

public class Qn_Number07
{
    public static boolean Password(char[] arr)
    {
        // Condition 1: Minimum 8 characters
        if(arr.length < 8)
        {
            return false;
        }

        // Condition 2: At least one digit
        for(int i = 0; i < arr.length; i++)
        {
            char ch = arr[i];

            if(ch >= '0' && ch <= '9')
            {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        // Approach 1: Direct input
        System.out.println("\n Approch 01");
        char[] arr1 = {'s','e','c','r','e','t','9','x'};

        System.out.println("Direct Input: " + Password(arr1));

        // Approach 2: User input using Scanner
        System.out.println("\n Approch 02");
        System.out.print("Enter password: ");
        String input = sc.nextLine();

        char[] arr2 = input.toCharArray();

        System.out.println("Scanner Input: " + Password(arr2));

        sc.close();
    }
}
