import java.util.Scanner;

public class TestException1 {
    public static void main(String[] args) {
        int a = 10;
        int b = new Scanner(System.in).nextInt();
// jkjj hhh hjj kkk fff
        try{
            System.out.println(a/b);
        } catch (ArithmeticException e) {
            e.printStackTrace();
        }
    }
}
