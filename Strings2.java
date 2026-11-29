public class Strings2

//compare toIgnoreCase()
//searching methods

//train()-- remove leading spaces and traling spaces only
// does not remove the spaces between words
//return type  : string
//used : user input,reading file, database values
/*public static void demoTrim()
{
    String name = " java is powerfull";

    System.out.println(name.trim());
}*/
public static void demoSplit()
{
    String str = "Java python CPP";

    String[] words = str.split(" ");

    for(String word: words)
    {
        System.out.println(word);

    }
    System.out.println();
}

// subindex(bigi till end) return character
public static void demoSubstring()
{
    String name = "Programming";
    System.out.println(str.subString(3));

    System.out.println();
}

public static void demoStringBiginEnd()
{
    String name = "Programming";

    System.out.println(name.substring(3,7));
    System.out.println();
}

//indexOf() -- return first occurence if found, if not then return -1
//used search,parsing,valida
public static void demoIndexOf()
{
    String name = "java";

    System.out.println()
}

//other indexof methods -- explore
//last indexof -- all

//valueof()--converts primitive data into string 
//overloaded method idu
//int,double,float,long,boolean,char etc
//used : concatination,display,file writing

public sttaic void demoValueOf()
{
    int number = 100;

    String str = String.valueOf(number);

    System.out.println(str);

    system.out.println();

}
//regular expression
//dot contains everything except newline, and only single chars
//dot contains letters,spl - char chars,numbers ects except newline
//do diff problems like this........(IMP.......)
public static void dempMatches()
{
    String str = "a";

    System.out.println(".");
    System.out.println();
}


public static void main(String[] args)
{
   demoSplit();
   demoSubstring();
   demoStringBiginEnd();
   demoValueOf();
}