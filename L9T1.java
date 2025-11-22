import java.util.Scanner;

public class L9T1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] students = new int[10];
        for (int i = 0; i < students.length; i++) {
            System.out.print("Enter the rating of Student " + (i + 1) + " from 1 to 10: ");
            students[i] = sc.nextInt();
            if(students[i] < 1 || students[i] > 10) {
                System.out.println("Invalid rating. Please enter a rating between 1 and 10.");
                i--;
            }
        }
        System.out.println("Student Ratings:");
        for (int i = 0; i < students.length; i++) {
            System.out.println("Student " + (i + 1) + ": " + students[i]);
        }
        int sum = 0;
        for(int i = 0; i < students.length; i++) {
            sum += students[i];
        }
        double average = (double) sum / students.length;
        System.out.println("Average rating: " + average);

        sc.close();
    }
}
