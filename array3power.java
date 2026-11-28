import java.util.Scanner;

public class array3power {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number");
        int num = sc.nextInt();
        int power = 1;

        for(int i=1 ; i <= num ; i++){
        power = power*3;
        }
        System.out.println("Power of 3 = " +power);

        sc.close();
        }
    }

