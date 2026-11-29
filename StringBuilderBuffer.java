public class StringBuilderBuffer 
{
    public static void main(String[] args)
    {
        demoAppend();
        demoInsert();
        demoDelete();
        demoReplace();
        demoReverse();
        demoSetCharAt();
        demoSetLength();
    }
    //append()  -- adds text to the end
    public static void demoAppend()
    {
        StringBuilder sb = new StringBuilder("Java");
        sb.append("Programming");
        System.out.println(sb);

    }
    //2) insert()
    public static void demoInsert()
    {
        StringBuilder sb = new StringBuilder("Jav");
        sb.insert(1,"a");
        System.out.println(sb);
    }

    //3) delete()
    public static void demoDelete()
    {
        StringBuilder sb = new StringBuilder("Java Programming");
        sb.delete(4,16);
        System.out.println(sb);
    }

    //4) replace()
    public static void demoReplace()
    {
        StringBuilder sb = new StringBuilder("Java");
        sb.replace(0,4,"python");//it will stop at befor 1 that why we given length
        System.out.println(sb);
    }

    //5)reverse()
    public static void demoReverse()
    {
        StringBuilder sb = new StringBuilder("Jav");
        sb.reverse();
        System.out.println(sb);
    }

    //6)capacity
    public static void demoCapacity()
    {
        StringBuilder sb = new StringBuilder("Java");
        System.out.println(sb.capacity());
    }

    //7) ensurecapacity() -- explore and write code

    //8)setCharAt()
    public static void demoSetCharAt()
    {
        StringBuilder sb = new StringBuilder("Java");
        sb.setCharAt(0,'k');
        System.out.println(sb);
    }
    //9)set length
    public static void demoSetLength()
    {
        StringBuilder sb = new StringBuilder("Programming");
        sb.setLength(7);
        System.out.println(sb);
    }

    //10) sub String
    public static void demoReverse()
    {
        StringBuilder sb = new StringBuilder("Jav");
        sb.reverse();
        System.out.println(sb);
    }
    //11) to string   explore and write code

    //string buffer --- same methods are available in stringBuffer too

    //1)difference : Tread safe(Synchronized)
    public static void demoStringBufferMethod()
    {
        StringBuffer sb = new StringBuffer("Java");
        sb.append("Programming");
        sb.reverse();
        System.out.println(sb);
    }
    
    

}
