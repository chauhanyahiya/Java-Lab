class functionoverloading
{
    public static void main(String[] args)
    {
        add(5,10,15);
        add(5,10);
    }   

    static void add(int a, int b, int c)
    {
        System.out.println("a+b+c = " + (a+b+c));
    }

    static void add(int a, int b)
    {
        System.out.println("a+b = " + (a+b));
    }
}