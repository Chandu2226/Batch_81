package java_fundamentals;

class Demo {
    public static void main(String[] args) throws ClassNotFoundException {

        Class.forName("java.lang.String");

        System.out.println("Driver Loaded Successfully");
    }
}