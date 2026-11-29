
public class String1
{
    public static void main(String[] args)
    {
        demo1();
        demo2();
        demo3();
        demo4();
        demo5();
        demo6();
        demo7();
        demo8();
        demo9();
        CountOvels();
        Consonents();
        UpperCase();
        Lowercase();
        CountDigits();
        CountSpecial();
        SearchChar();

        Consonents();
        CountDigits();
        Largest();
        Smallest();
        Largest1();
        LargestforString();
        Reverse();
        ReverseforString();
        LengthOflastWord();// leetcode 58 IMP for EXAM
        MaxWords();//leetcode qn 2114 max num of words found in sentence
        demoCompareTo();

        
    }

    // demo1: Character to ASCII value
    public static void demo1()
    {
        char ch = 'A';

        System.out.println(ch);
        System.out.println((int)ch);
    }

    // demo2: Assign ASCII value to char
    public static void demo2()
    {
        char ch = 65;

        System.out.println(ch);
        System.out.println((int)ch);
        System.out.println((char)(ch + 1));
    }

    // demo3: Empty method for future practice
    public static void demo3()
    {

    }

    // demo4: Uppercase to lowercase
    public static void demo4()
    {
        char ch = 'A';

        System.out.println((char)(ch + 32));
    }

    // demo5: Create a character array
    public static void demo5()
    {
        char[] temp = new char[5];

        for(int i = 0; i < temp.length; i++)
        {
            System.out.println((int)temp[i]);
        }
    }

    // demo6: Find character array length
    public static void demo6()
    {
        char[] temp = {'A', 'B'};

        System.out.println(temp.length);
    }

    // demo7: Initialize using ASCII values
    public static void demo7()
    {
        char[] temp = {65, 66, 67, 68};

        for(int i = 0; i < temp.length; i++)
        {
            System.out.print(temp[i] + " ");
        }

        System.out.println();
    }

    // demo8: Partial initialization
    public static void demo8()
    {
        char[] temp = new char[5];

        temp[0] = 'A';
        temp[1] = 'B';

        for(int i = 0; i < temp.length; i++)
        {
            System.out.print(temp[i] + " ");
        }

        System.out.println();
    }

    // demo9: String creation, find length and print
    public static void demo9()
    {
        String name = "Algo";

        System.out.println(name);
        System.out.println(name.length());
    }
    //count vowels
    
public static void CountOvels()
{
    char[] name = {'A','M','R','U','T','H','A'};

    int vowelCount = 0;

    for(int i = 0; i < name.length; i++)
    {
        char ch = name[i];

        if(ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U' ||
           ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
        {
            vowelCount++;
        }
    }

    System.out.println("Vowel count: " + vowelCount);
    System.out.println();
}


    // count vowel for String
    
public static void CountVowels()
{
    String name = "AMRUTHA";

    int vowelCount = 0;

    for(int i = 0; i < name.length(); i++)
    {
        char ch = name.charAt(i);

        if(ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U' ||
           ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
        {
            vowelCount++;
        }
    }

    System.out.println("Vowel count: " + vowelCount);
}

// consonent home work
public static void Consonents()
{
    char[] name = {'A','M','R','U','T','H','A'};

    int consonents = 0;
    for(int i = 0; i < name.length; i++)
    {
        char ch = name[i];
        if(!(ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U' ||
           ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'))
           {
            consonents++;
           }
    }
    System.out.println("number of consonents in name:" + consonents);
}

// count upper case letter in charecter array and String 
public static void UpperCase()
{
    String name = "Amrutha";

    int upperCase = 0;
    for(int i = 0; i < name.length(); i++)
    {
        char ch = name.charAt(i);
        if(ch >= 'A' && ch <= 'Z')
        {
            upperCase++;
        }
    }
    System.out.println("UpperCase: " + upperCase);
}

//Lower case HomeWork
public static void Lowercase()
{
    char[] name = {'A','m','m','U'};
    int LowerCase = 0;
    for(int i = 0; i < name.length; i++)
    {
        char ch = name[i];
        if(ch >= 'a' && ch <= 'z')
        {
            LowerCase++;
        }
    }
    System.out.println("Lowercase in the name:" + LowerCase);
}

//count digits in a given String
public static void CountDigits()
{
    String name = "Amrutha4757";
    int Count = 0;

    for(int i = 0; i < name.length(); i++)
    {
        char ch = name.charAt(i);
        if(ch >= '0' && ch <= '9')
        {
            Count++;
        }
    }
    System.out.println("digits in the name:" + Count);

}


    // Count digits in a String
    public static void CountStringDigits()
    {
        String name = "Amrutha123";

        int digitCount = 0;
        System.out.println("\nCount the digits");
        for(int i = 0; i < name.length(); i++)
        {
            char ch = name.charAt(i);

            if(ch >= '0' && ch <= '9')
            {
                digitCount++;
            }
        }

        System.out.println("Digit count: " + digitCount);
    }

//ASCII value

//count the special charcter


public static void CountSpecial()
{
    String name = "Amrutha@123#";

    int specialCount = 0;
    System.out.println("\nCount only Special char");
    for(int i = 0; i < name.length(); i++)
    {
        char ch = name.charAt(i);

        if(!((ch >= 'A' && ch <= 'Z') ||
             (ch >= 'a' && ch <= 'z') ||
             (ch >= '0' && ch <= '9')))
        {
            specialCount++;
        }
    }

    System.out.println("Special character count: " + specialCount);
}

//java search 0 bolean -> true else -> false
public static void SearchChar()
{
    char[] temp = {'j','a','v','a'};

    char key = 'o';
    //int count = 0;

    boolean found = false;//no 

    for(int i = 0; i < temp.length; i++)
    {
        if(temp[i] == key)
        {
            found = true;
            break; //count++
        }
    }
    if(found)
    {
        System.out.println(key + "found");
    }
    else
    {
        System.out.println(key + " " + "not found");
    }

}

//i/p programming o/p 'g' count
public static void CountKey()
{
    char[] temp = 
}

//find largest charecter i/p -> BACD o/p-> D use ASCII
public static void Largest()
{
    char[] name = {'B','A','C','D'};
    int largest = name[0];
    for(int i = 0; i < name.length; i++)
    {
        char ch = name[i];
        if(ch > largest)
        {
            largest = ch;
        }
    }
    System.out.println("largest:" + (char)largest);
}
//find smallest charecter i/p -> BSCD o/p -> A 
public static void Smallest()
{
    char[] name = {'B','S','C','D'};
    int smallest = name[0];
    for(int i = 0; i < name.length; i++)
    {
        char ch = name[i];
        if(ch < smallest)
        {
            smallest = ch;
        }
    }
    System.out.println("smallest:" + (char)smallest);
}
//find occurences
//replace vowels with "*" i/p -> Programming o/p pr*gr*mm*ng
//replace digits with "#" i/p-> java123 o/p -> java###
//check palindrome i/p madam o/p -> yes
//Search char imp qn

//reverse char array
public static void Reverse()
{
    char[] name = {'j','a','v','a'};
    int left = 0;
    int right = 0;

    while(left < right)
    {
        char temp = name[left];
        name[left] = name[right];
        name[right] = temp;

        left++;
        right--;
    }
    System.out.println("after Swap:");

    for(char ch : name)
    {
        System.out.println(ch);
    }
    System.out.println();
}

//reverse for string
public static void ReverseforString()
{
    String name = "java";
    String answer = "";
    for(int i = name.length()-1; i >= 0; i--)
    {
       answer = answer + name.charAt(i);
    }
    System.out.println("reverse:" + answer);
}

//leetcode 58 length of last word for String very imp for Exam
public static void LengthOflastWord()
{
    String sentence = "Hello world";

    int count = 0;

    int i = sentence.length()-1;

    //ignore the spaces
    while(i >= 0 && sentence.charAt(i) == ' ')
    {
        i--;
    }

    //count words
    while(i >= 0 && sentence.charAt(i) != ' ')
    {
        count++;
        i--;
    }
    System.out.println("Length of last word: " + count);
}

//////////////
public static void Largest1()
    {
        char[] name = {'J','a','v','a'};
        char largest = name[0];
        for(int i = 1; i < name.length; i++)
        {
            if(name[i] > largest)
            {
                largest = name[i];
            }
        }
        System.out.println("largest" + largest);
    }

    //String 

   
public static void LargestforString()
{
    String name = "java";

    char largest = name.charAt(0);

    for(int i = 1; i < name.length(); i++)
    {
        if(name.charAt(i) > largest)
        {
            largest = name.charAt(i);
        }
    }

    System.out.println("Largest: " + largest);
}

//leetcode 557
/*public static void ReverseWords()
{
    char[] sentence = {'L','e','t','\','s',' ','c','o','d','e'};
    int start = 0;
    for(int end = 0; end < sentence.length(); end++)
{
    if(end == sentence.length || sentence[ens] == ' ')
{
    int left = start;
    inr right = end - 1;

    while(left < right)
{
    char temp = sentence[left];
    sentence[left] = sentence[right];
    sentence[right] = temp;

    left++;
    right--;
    }
    }
    }

}*/

//leetcode qn 2114 max num of words found in sentence
//int word = 1 because without 1 word it not a sentence
//actully vr checking space here


public static void MaxWords()
{
    String[] sentence = {"I love java", "java is very easy", "I love DSA"};

    int maxWords = 0;//initially maxWords = -

    for(int i = 0; i < sentence.length; i++)
    {
        int word = 1;//min our word will be there

        for(int j = 0; j < sentence[i].length(); j++)
        {
            if(sentence[i].charAt(j) == ' ')//looking for space tp countit as
            {
                word++;
            }
        }

        if(word > maxWords)
        {
            maxWords = word;
        }
    }

    System.out.println("Max words: " + maxWords);
}

//String Inbuild Methods

//toStringArray()
//copy string into array
//need: As string 

public static void demoTocharArray()
{
    Stirng name = "algo";

    char[] arr = name.toCharArray();
    System.out.println("Original:" "name");
    System.out.println("Char Array:")
}

//equals() -- compare two string exat equality
//actuall equal compare the content

public static void demoEquals()
{
    String str1 = "Java";
    String str2 = "Java";
    String str3 = "Java";

    System.out.println(str1.equals(str2));//true
    System.out.println(str1.equals(str3));//false
}

//equals ignore case compare s to string but wont consider case senitive letters
//upper case4 and lower case letters are treated as equal
//syntax :str1.equalsIgnoreCase(str2);
public static void demoEquals1()
{
    String str1 = "Java";
    String str2 = "Java";
    String str3 = "Java";

    System.out.println(str1.equalsIgnoreCase(str2));//true
    System.out.println(str1.equalsIgnoreCase(str3));//false
}

//very very important........
//comparesTo--> compare strings lexicographically
//return : 0 -- if string are equal
//<0 -- if first string comes bfr second
//>0 --> if string come after second
//comparision is based on the unicode values
//
public static void demoCompareTo()
{
    String str1 = "Apple";
    String str2 = "Banana";
    String str3 = "Apple";
    String str4 = "App";

    System.out.println(str1.compareTo(str4));//2
    System.out.println(str1.compareTo(str2));//-1
    System.out.println(str1.compareTo(str3));//0
    System.out.println(str2.compareTo(str1));//1 if v change the A to a o/p id -32

    System.out.println();

} 

public static void demoCompareToIgnoreCase()
{
    String str1 = "Java";
    String str2 = "Java";
    String str3 = "python";
    String str4 = "App";

    System.out.println(str1.compareToIgnoreCase(str4));//2
    System.out.println(str1.compareToIgnoreCase(str2));//-1
    System.out.println(str1.compareToIgnoreCase(str3));//0
    System.out.println(str2.compareToIgnoreCase(str1));//1 if v change the A to a o/p id -32
}



}
