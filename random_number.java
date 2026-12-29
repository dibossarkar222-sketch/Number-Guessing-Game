import java.util.Scanner;

public class random_number {
    public static void main(String[] args) {
        // mini project
        System.out.println("Take your guessing number from 0 to 99");
        Scanner sc = new Scanner(System.in);
        int myNum = (int) (Math.random() * 100);// 0 to 99
        int num = 0;
        do {
            System.out.println("Guess your number: ");
            num = sc.nextInt();
            if (myNum == num) {
                System.out.println("wo ho , Correct number ");
                break;
            } else if (num > myNum) {
                System.out.println("your number is bigger than the random number");
            } else {
                System.out.println("your number is less than the random number ");
            }

        } while (num >=0);// user jotokkhon input nibe sei range ta
        System.out.print("Random number was ");
        System.out.println(myNum);
        System.out.print("My number is ");
        System.out.println(num);
        sc.close();
    }
    

}
