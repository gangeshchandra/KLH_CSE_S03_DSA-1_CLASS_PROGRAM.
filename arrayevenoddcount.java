import java.util.Scanner;

public class arrayevenoddcount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a [] = new int[5];
        int even = 0;
        int odd = 0;

        System.out.println("Enter 5 elements");

        for(int i = 0 ; i < 5 ; i++){
            a[i] = sc.nextInt();

        }
        for(int i = 0 ;i < 5; i++){
             if (a[i]%2 == 0){
                even++;
             }else{
                odd++;
        }
    }
    System.out.println("Even numbers = " +even);
    System.out.println("Odd numbers = " +odd);
sc.close();
}
}
