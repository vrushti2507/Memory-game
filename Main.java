import java.util.*;

public class Main {
    public static void main(String[] args) throws InterruptedException {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int level = 1;

        System.out.println(" Memory Game!");
        System.out.println("Remember the numbers shown!");

        while (true) {

            ArrayList<Integer> sequence = new ArrayList<>();

            System.out.println("\nLevel " + level);

            // Generate sequence
            for (int i = 0; i < level; i++) {
                int num = rand.nextInt(9) + 1;
                sequence.add(num);
                System.out.print(num + " ");
                Thread.sleep(800);
            }

            // Clear screen effect
            System.out.println("\n".repeat(20));

            // User input
            System.out.println("Enter the sequence:");
            for (int i = 0; i < level; i++) {
                int input = sc.nextInt();
                if (input != sequence.get(i)) {
                    System.out.println("Wrong! Game Over.");
                    System.out.println("You reached level: " + level);
                    sc.close();
                    return;
                }
            }

            System.out.println("✅ Correct!");
            level++;
        }
    }
}