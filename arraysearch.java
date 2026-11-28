import java.util.Scanner;

class arraysearch {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a[] = new int[5];
        int search=0;
        int found = 0;

        System.out.println("Enter 5 elements:");

        for (int i = 0; i < 5; i++) {
            a[i] = sc.nextInt();
        }

        System.out.println("Enter element to search:");
        search = sc.nextInt();

        for (int i = 0; i < 5; i++) {
            if (a[i] == search) {
                found = 1;
                break;
            }
        }

        if (found == 1) {
            System.out.println("Element found");
        } else {
            System.out.println("Element not found");
            sc.close();
        }
    }
}
