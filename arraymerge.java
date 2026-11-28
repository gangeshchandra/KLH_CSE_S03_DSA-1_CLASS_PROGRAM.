import java.util.Scanner;

public class arraymerge {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter no.of elements in 1st array");
        int n1 = sc.nextInt();

        int a[] = new int[n1];
        
        System.out.println("Enter elements in 1st");
        for(int i=0;i<n1;i++ ){
            a[i]=sc.nextInt();
        }
        System.out.println("Enter no.of elements in 2nd array");
        int n2 = sc.nextInt();

        int b[] = new int[n2];

        System.out.println("Enter elements in 2nd ");
        for (int i=0;i<n2;i++){
            b[i]=sc.nextInt();
        }
         int c[] = new int[n1+n2];
         for (int i=0;i<n1;i++){
            c[i] = a[i];
         }
         for(int i=0;i<n2;i++){
            c[n1+i]=b[i];

         }
         System.out.println("Merged array");
         for(int i=0;i<n1+n2;i++){
            System.out.println(c[i]+" ");
         }
         sc.close();
    }
    
}