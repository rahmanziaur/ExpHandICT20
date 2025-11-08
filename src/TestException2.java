import java.util.Scanner;

public class TestException2 {
    public static void main(String[] args) throws ArithmaitcExpByICT20  {
        int a = 10;
        int b = new Scanner(System.in).nextInt();

        if (b<=0)
            throw new ArithmaitcExpByICT20("Invalid Div by ICT 20");
        System.out.println(a/b);

    }
}
