import java.util.Scanner;
public class L9T2 {
    public static void modify(int[] array) {
        for (int i = 0; i < array.length; i++) {
            array[i] = array[i] * 3;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {1,2,3,4,5,6,7,8,9,10};
        modify(arr);
        System.out.println("Modified array:");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        sc.close();
    }
}
