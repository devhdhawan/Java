package Exceptions;

public class TryCatchEx {
    public static void test() throws NullPointerException {
        System.out.println("ArithmeticException");
        int result = 1/0;
        System.out.println(result);
    }
    public static void main(String[] args) {
        test();
    }
}
