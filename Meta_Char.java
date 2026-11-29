public class Meta_Char
{
    public static void main(String[] args)
    {
        checkDigit();
        checkNonDigit();
        AnyOneWhiteSpace();
        plusOperator();
        exactCountQuant();
        minMaxQuant();
        qstnMarkQuant();
    }

    //1) \d -- > Matches one digit
    public static void checkDigit()
    {
        String str = "g";

        System.out.println(str.matches("\\d"));//extra var alli store agutte
        System.out.println("A".matches("\\d"));
    }
        
      //2)matches words
      public static void checkWord()
        {
            System.out.println("A".matches("\\w"));
            System.out.println("9".matches("\\w"));
            System.out.println("@".matches("\\w"));
            System.out.println("_".matches("\\w"));
            System.out.println();
        }

    
    //
    public static void checkNonDigit()
    {
        System.out.println("A".matches("\\D"));//true
        System.out.println("5".matches("\\D"));//false
        System.out.println(" ".matches("\\D"));//true
    }

    //any one white space
    public static void AnyOneWhiteSpace()
    {
        System.out.println("A".matches("\\S"));//true
        System.out.println(" ".matches("\\S"));//false
        System.out.println("B".matches("\\d"));//false
    }

    //Quantifier 
    //1)
    /*public static void starQuant()
    {
        String s1 = 
        System.out.println();
    }*/

    //+ operatoe
    public static void plusOperator()
    {
        String s1 = "abc";
        String s2 = "";
        String s3 = "aaabbb";

        System.out.println(s1.matches("[abc]"));
        System.out.println(s1.matches("[abc]+"));
        System.out.println(s1.matches("[abc]"));


    }
    //exact count -- {count}
    public static void exactCountQuant()
    {
        String s1 = "abc";
        String s2 = "";
        String s3 = "abcd";

        System.out.println(s1.matches("[abc]{3}"));
        System.out.println(s1.matches("[abc]{3}"));
        System.out.println(s1.matches("[abc]{3}"));
    }

    //{min,max}
    public static void minMaxQuant()
    {
        String s1 = "abccba";
        String s2 = "ab";
        String s3 = "abccbaaa";

        System.out.println(s1.matches("[abc]{3,7}"));//true
        System.out.println(s1.matches("[abc]{3,7}"));//false
        System.out.println(s1.matches("[abc]{3,7}"));//false
    }

    //? ------ 0 or 1
    public static void qstnMarkQuant()
    {
        String s1 = "ac";
        String s2 = "abc";
        String s3 = "abbc";

        System.out.println(s1.matches("[ab?c]"));
        System.out.println(s1.matches("[abc]+"));
        System.out.println(s1.matches("[ab?c]"));
    }

}
