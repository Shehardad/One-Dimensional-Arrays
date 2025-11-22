import java.util.Scanner;

public class L9A4 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter a number to choose menu:");
        System.out.println("1: Input and display the array");
        System.out.println("2: Search element in array");
        System.out.println("3: Find largest and smallest element");
        System.out.println("4: Copy data to another array");

        int choice = input.nextInt();

        switch (choice) {
            case 1: {
                int[] array = inputArray();
                displayArray(array);
                break;
            }
            case 2: {
                int[] array = inputArray();
                System.out.println("Enter number to search:");
                int searchKey = input.nextInt();
                searchElement(array, searchKey);
                break;
            }
            case 3: {
                int[] array = inputArray();
                int largest = findLargest(array);
                int smallest = findSmallest(array);
                array[0] = largest;
                array[array.length - 1] = smallest;
                System.out.println("Updated array:");
                displayArray(array);
                break;
            }
            case 4: {
                int[] array = inputArray();
                int[] copiedArray = new int[array.length];
                copyArray(array, copiedArray);
                System.out.println("Copied array:");
                displayArray(copiedArray);
                break;
            }
            default:
                System.out.println("Invalid choice.");
        }

        input.close();
    }

    public static int[] inputArray() {
        Scanner input = new Scanner(System.in);
        int[] array = new int[10];
        for (int i = 0; i < array.length; i++) {
            System.out.print("A[" + i + "] = ");
            array[i] = input.nextInt();
        }
        return array;
    }

    public static void displayArray(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.println("A[" + i + "] = " + array[i]);
        }
    }

    public static void searchElement(int[] array, int key) {
        boolean found = false;
        for (int i = 0; i < array.length; i++) {
            if (array[i] == key) {
                System.out.println("Element found at A[" + i + "] = " + array[i]);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Element not found.");
        }
    }

    public static int findLargest(int[] array) {
        int max = array[0];
        for (int value : array) {
            if (value > max) {
                max = value;
            }
        }
        return max;
    }

    public static int findSmallest(int[] array) {
        int min = array[0];
        for (int value : array) {
            if (value < min) {
                min = value;
            }
        }
        return min;
    }

    public static void copyArray(int[] source, int[] destination) {
        for (int i = 0; i < source.length; i++) {
            destination[i] = source[i];
        }
    }
}