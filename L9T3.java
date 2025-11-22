import java.util.Scanner;

public class L9T3 {
    public static void copiedReverseArray(char[] arr1, char[] arr2) {
        for(int i = 0; i < arr1.length; i++) {
            arr2[i] = arr1[arr1.length - 1 - i];
        }
        System.out.println("Copied Reversed Array:");
        for (int i = 0; i < arr2.length; i++) {
            System.out.print(arr2[i] + " ");
        }
        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[] arr = new char[10];
        System.out.println("Enter an array:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.next().charAt(0);
        }
        System.out.println("Original Array:");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        char[] arrCopy = new char[10];
        copiedReverseArray(arr, arrCopy);
        sc.close();
    }
    
}
