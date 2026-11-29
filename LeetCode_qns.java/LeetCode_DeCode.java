package LeetCode_qns.java;
//Decode compressed string
//input : a3b4c2
//out:aaabbbbccc
//use : String Builder + parsing
//tc:
//sc:
public class LeetCode_DeCode 
{
    public static void main(String[] args)
    {
        testDecode("a3b4c2");
        testDecode("x1ys");
        testDecode("m2n3");
        //testDecode("a12b123");  its wrong input 

    }
    //test Method
    public static void testDecode(String input)
    {
        System.out.println("input:"+input);
        System.out.println("result:"+decode(input));
    }

    //logic
    public static String decode(String input)
    {
        StringBuilder answer = new StringBuilder();//16 space

        for(int i=0; i < input.length(); i=i+2)
        {
            //read char
            char currentCharacter = input.charAt(i);//a

            //read digit
            int number = input.charAt(i+1) - '0';//a3b4c2 technically v called for this parsing(convert formate to another)
            //int number = '3'  -'0' = 3
            //int number = 51   -48 = 3

            //append
            for(int count = 1; count <= number; count++)
            {
                answer.append(currentCharacter);
            }

        }
        return answer.toString();
    }
}
