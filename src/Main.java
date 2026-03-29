import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
    System.out.println(sum(4)) ;
    System.out.println(sumPow(4, 3)) ;
    int[] arr = {1, 2, 3, 4};
    System.out.println(sumArr(arr, arr.length));
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    reverse(n, sc);
    }
    


    public static int sum (int n ){         // Task 1
        if (n == 0) {
            return 0;
        }
        return n * n + sum(n - 1) ;
    }
    // Time Complexity: O(n) function calls itself n times decreasing on 1
    // Space Complexity: O(n) deep of recursion is n times

    public static int sumPow (int b, int n){   // Task 3
        if (n == 0) {
            return 1;
        }
        return (int) (Math.pow(b,n) + sumPow(b, n-1));

    }
    // Time Complexity: O(n) We have n recursion call and Math.pow have O(1)
    // Space Complexity: O(n) recursion death = n

    public static void reverse(int n, Scanner sc) { // Task 4
        if (n == 0) {
            return;
        }
        int x = sc.nextInt();
        reverse(n - 1, sc);
        System.out.print(x + " ");
    }
    // Time Complexity: O(n) we read and compute only n elements
    // Space Complexity: O(n) stack of recursion store n elements

    public static int sumArr(int[] arr, int n){     // Task 2
    if (n == 0){
        return 0 ;
    }
    return arr[n-1] + sumArr(arr,n-1);
    }
    // Time Complexity: O(n)   every element of array compute only one times
    // Space Complexity: O(n) recursion create n calls
}