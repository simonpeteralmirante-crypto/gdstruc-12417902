public class Main
{
    public static void main(String[] args)
    {
        int[] numbers = new int[10];

        numbers[0] = 67;
        numbers[2] = 52;
        numbers[1] = 6;
        numbers[3] = 34;
        numbers[4] = 85;
        numbers[5] = 12;
        numbers[6] = 10;
        numbers[7] = 4;
        numbers[8] = 82;
        numbers[9] = 49;

        System.out.println("Before Bubble Sort");
        printArrayElements(numbers);

        System.out.println("\n\nBubble Sort");
        bubbleSort(numbers);
        printArrayElements(numbers);

        System.out.println("\n\nSelection Sort");
        selectionSort(numbers);
        printArrayElements(numbers);
    }

    private static void bubbleSort(int[] arr)
    {
        for (int lastSortedIndex = arr.length - 1; lastSortedIndex > 0; lastSortedIndex--)
        {
            for (int i = 0; i < lastSortedIndex; i++)
            {
                if (arr[i] < arr[i + 1]) // desc modified
                {
                    int temp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = temp;
                }
            }
        }
    }
    private static void printArrayElements(int[] arr)
    {
        for (int num : arr)
        {
            System.out.print(num + " ");
        }
    }

    private static void selectionSort(int[] arr)
    {
        for (int lastSortedIndex = arr.length - 1; lastSortedIndex > 0; lastSortedIndex--)
        {
            int largestIndex = 0;

            for (int i = 1; i <= lastSortedIndex; i++)
            {
                if (arr[i] < arr[largestIndex])
                {
                    largestIndex = i;
                }
            }

            int temp = arr[lastSortedIndex];
            arr[lastSortedIndex] = arr[largestIndex];
            arr[largestIndex] = temp;
        }
    }
}