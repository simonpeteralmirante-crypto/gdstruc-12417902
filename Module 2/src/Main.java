import java.util.List;
import java.util.ArrayList;

public class Main
{
    public static void main(String[] args)
    {
        // List<Player> playerList = new ArrayList<>();
        /*playerList.add(new Player(1, "Simonawesome12", 1));
        playerList.add(new Player(2, "xX_GregoryDaBlack_Xx", 8));
        playerList.add(new Player(3, "FortniteBattlePa55", 97));
        playerList.add(new Player(4, "Jake", 2));
        playerList.add(new Player(5, "PewDiePie", 99));*/
        Player simon = new Player(1, "Simonawesome12", 1);
        Player greg = new Player(2, "xX_GregoryDaBlack_Xx", 8);
        Player fortnite = new Player(3, "FortniteBattlePa55", 97);

        PlayerLinkedList playerLinkedList = new PlayerLinkedList();

        playerLinkedList.addToFront(simon);
        playerLinkedList.addToFront(greg);
        playerLinkedList.addToFront(fortnite);


        playerLinkedList.printList();
        System.out.println("Size: " + playerLinkedList.getSize());
        System.out.println("Contains FortniteBattlePa55: " + playerLinkedList.contains(new Player(3, "FortniteBattlePa55", 97)));
        System.out.println("Index of Simonawesome12: " + playerLinkedList.indexOf(new Player(1, "Simonawesome12", 1)));

        System.out.println("\nRemoved: " + playerLinkedList.removeFromFront().getPlayer());
        playerLinkedList.printList();
        System.out.println("Size: " + playerLinkedList.getSize());

        // System.out.println(playerList.getLast());

        //playerList.remove(3);

        //System.out.println(playerList.contains(new Player(3, "FortniteBattlePa55", 97)));
        //System.out.println(playerList.indexOf(new Player(3, "FortniteBattlePa55", 97)));
        /*int count = 1;
        for (Player player : playerList)
        {
            System.out.println(count + ". " + player);
            count++;
        }*/

    }
}