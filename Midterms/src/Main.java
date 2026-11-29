import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Main
{
    public static void main(String[] args)
    {
        Random random = new Random();
        CardStack playerDeck = new CardStack(30);
        CardStack discardPile = new CardStack(30);
        List<Card> playerHand = new ArrayList<>();

        String[] cardNames = {"Harden", "Soften", "Fireball", "Heal", "Spit", "Explode"};

        for (int i = 0; i < 30; i++)
        {
            String randomName = cardNames[random.nextInt(cardNames.length)];
            playerDeck.push(new Card(randomName));
        }

        int round = 1;

        while (!playerDeck.isEmpty())
        {
            System.out.println("--- Round " + round + " ---");

            int command = random.nextInt(3);
            int x = random.nextInt(5) + 1;

            if (command == 0)
            {
                System.out.println("Command: Draw " + x + " card(s)");
                for (int i = 0; i < x; i++)
                {
                    if (playerDeck.isEmpty())
                    {
                        break;
                    }
                    playerHand.add(playerDeck.pop());
                }
            }
            else if (command == 1)
            {
                System.out.println("Command: Discard " + x + " card(s)");
                for (int i = 0; i < x; i++)
                {
                    if (playerHand.isEmpty())
                    {
                        break;
                    }
                    Card discardedCard = playerHand.remove(playerHand.size() - 1);
                    discardPile.push(discardedCard);
                }
            }
            else
            {
                System.out.println("Command: Get " + x + " card(s) from discarded pile");
                for (int i = 0; i < x; i++)
                {
                    if (discardPile.isEmpty())
                    {
                        break;
                    }
                    playerHand.add(discardPile.pop());
                }
            }

            System.out.println("Player Hand: " + playerHand);
            System.out.println("Remaining cards in Player Deck: " + playerDeck.size());
            System.out.println("Cards in Discarded Pile: " + discardPile.size());
            System.out.println();

            round++;
        }

        System.out.println("Player deck is empty. Hit or miss, I guess they never miss. huh!");
    }
}