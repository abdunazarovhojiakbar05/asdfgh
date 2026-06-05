package uz.hojiakbar.functional_interface;

public class App1 {
    public static void main(String[] args) {
        MyTest<Integer, Boolean> myTest = num -> num % 2 == 0;
        System.out.println(myTest.test(4));

    }
}
