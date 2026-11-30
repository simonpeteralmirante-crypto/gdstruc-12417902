public class Main
{
    public static void main(String[] args)
    {
        Player simon = new Player(1, "Simonawesome12", 1);
        Player greg = new Player(2, "xX_GregoryDaBlack_Xx", 8);
        Player fortnite = new Player(3, "FortniteBattlePa55", 97);
        Player pewdiepie = new Player(4, "PewDiePie", 100);
        Player rocky = new Player(5, "rocky", 110);

        SimpleHashTable hashTable = new SimpleHashTable();
        hashTable.put(simon.getUserName(), simon);
        hashTable.put(greg.getUserName(), greg);
        hashTable.put(fortnite.getUserName(), fortnite);
        hashTable.put(pewdiepie.getUserName(), pewdiepie);
        hashTable.put(rocky.getUserName(), rocky);

        hashTable.printHashTable();

        System.out.println("\nRemoved: " + hashTable.remove(pewdiepie.getUserName()));
        System.out.println();
        hashTable.printHashTable();
    }
}