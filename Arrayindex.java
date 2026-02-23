import java.util.Scanner;

class arrayindex {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = new int[5];

        try {

                System.out.println("Enter 5 elements:");
                for (int i = 0; i < 5; i++) {
                    arr[i] = sc.nextInt();
                }

            System.out.print("Enter an index to access: ");
            int index = sc.nextInt();

            System.out.println("Element at index " + index + " is: " + arr[index]);
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Exception caught: Array index is out of bounds!");
        }

        System.out.println("Program continues normally...");
        sc.close();
    }
}
