import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {

        int num = 50;
        Scanner scanner = new Scanner(System.in);

        while (true){
            System.out.print("원하는 수를 입력하세요 : ");
            int num2 = scanner.nextInt();

            if (num > num2){
                System.out.println("더 큰 수");
            } else if (num2 > num) {
                System.out.println("더 작은수");
            } else {
                System.out.println("정답");
                break;
            }
        }



    }
}
