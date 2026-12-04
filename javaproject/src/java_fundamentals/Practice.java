package java_fundamentals;

public class Practice {

    static int a = 10;
    int b = 20;

    static {
        System.out.println("Static Block 1");
    }

    {
        System.out.println("Instance Block");
    }

    static void method1(Practice obj) {

        System.out.println("A = " + a);
        System.out.println("B = " +obj. b);
    }

    void method2() {

        System.out.println("Method 2");
        method1(this);
    }

    public static void main(String[] args) {

        System.out.println("Main Started");

        Practice t = new Practice();

        t.method2();

        System.out.println("Main Ended");
    }
}