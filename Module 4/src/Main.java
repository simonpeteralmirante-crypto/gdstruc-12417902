import java.util.Random;
import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        ArrayQueue queue = new ArrayQueue(5);
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        /*
        queue.add(new Player(1, "Simonawesome12", 1));
        queue.add(new Player(2, "xX_GregoryDaBlack_Xx", 8));
        queue.add(new Player(3, "FortniteBattlePa55", 97));

        queue.printQueue();
        queue.add(new Player(4, "Rocky", 100));

        System.out.println("After adding element:\n");
        queue.printQueue();

        queue.remove();
        System.out.println("After popping element:\n");
        queue.printQueue();
        */

        int gamesMade = 0;
        int turn = 1;
        int playerId = 1;

        while (gamesMade < 10)
        {
            System.out.println("=== Turn " + turn + " ===");

            int x = random.nextInt(7) + 1;
            System.out.println(x + " player(s) joined the queue.");

            for (int i = 0; i < x; i++)
            {
                int level = random.nextInt(100) + 1;
                queue.add(new Player(playerId, "Player" + playerId, level));
                playerId++;
            }

            System.out.println("\nPlayers in queue (" + queue.size() + "):");
            queue.printQueue();

            if (queue.size() >= 5)
            {
                gamesMade++;
                System.out.println("\nGame " + gamesMade + " started! Matched players:");
                for (int i = 0; i < 5; i++)
                {
                    System.out.println(queue.remove());
                }

                System.out.println("\nRemaining players in queue (" + queue.size() + "):");
                queue.printQueue();
            }

            System.out.println("\nPress Enter to end turn...");
            scanner.nextLine();

            turn++;
        }

        System.out.println("10 games have been successfully made. Goodbye.");

    }
}