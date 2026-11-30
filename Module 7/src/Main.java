public class Main
{
    public static void main(String[] args)
    {
        Tree tree = new Tree();

        tree.insert(7);
        tree.insert(21);
        tree.insert(98);
        tree.insert(4);
        tree.insert(52);
        tree.insert(88);
        tree.insert(-9);
        tree.insert(1);
        tree.insert(64);
        tree.insert(100);

        //tree.traverseInOrder();
        System.out.println(tree.get(100));

        tree.traverseInOrderDescending();
        System.out.println("Min: " + tree.getMin());
        System.out.println("Max: " + tree.getMax());
    }
}