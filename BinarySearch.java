import java.util.Scanner;


public class BinarySearch {
    public static void main(String[] args) {

        int[] ports = {
                21, 22, 25, 53, 80, 110, 143, 443, 3306
        };

        Scanner input = new Scanner(System.in);

        System.out.print("Enter port number: ");
        int target = input.nextInt();

        int low = 0;
        int high = ports.length - 1;
        int comparisons = 0;
        boolean found = false;

        while (low <= high) {

            int mid = (low + high) / 2;
            comparisons++;

            if (ports[mid] == target) {

                System.out.println("\nPort found!");
                System.out.println("Port Number: " + ports[mid]);
                System.out.println("Position: " + (mid + 1));

                found = true;
                break;
            }

            else if (ports[mid] < target) {
                low = mid + 1;
            }

            else {
                high = mid - 1;
            }
        }

        if (!found) {
            System.out.println("Port not found");
        }

        System.out.println("Number of comparisons: " + comparisons);

        input.close();
    }
}

