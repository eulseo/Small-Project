import java.util.Scanner;

public class NumberGame {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int num = 50;

        System.out.print("숫자를 입력해주세요 : ");
        int input = scanner.nextInt();

        if (input > num){
            System.out.println("입력하신 숫자가 더 큰 수 입니다.");
        } else if (input < num) {
            System.out.println("입력하신 숫자가 더 작은 수 입니다.");
        } else {
            System.out.println("같은 숫자 입니다.");
        }
    }
}
