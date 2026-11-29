public class Regex 
{
    public static void main(String[] args)
    {
        String str = "a";

        System.out.println(str.matches("."));
        System.out.println();
        System.out.println(str.matches("[abc]"));
        System.out.println(str.matches("[abc][vz]"));
        System.out.println(str.matches("[^abc]"));


    }
}
