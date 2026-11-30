public class Main
{
    public static void main(String[] args)
    {
        int numbers[] = {1, 35, -13, 90, 85, 12, -43, 75, 45, 100, 3, 71, 88};
        int noFives[] = {1, 2, 3, 4, 6, 7};

        // System.out.println(linearSearch(numbers, 75));
        // System.out.println(linearSearch(numbers, 404));
        // System.out.println(binarySearch(numbers, 100));
        // System.out.println(binarySearch(numbers, 101));

        // The Five Hundred Miles Search Algorithm by Simon
        // Checks if an array contains data that is divisible by 5 and returns true, otherwise returns false

        System.out.println(fiveHundredMilesSearch(numbers));
        System.out.println(fiveHundredMilesSearch(noFives));
    }

    public static boolean fiveHundredMilesSearch(int[] input)
    {
        for (int i = 0; i < input.length; i++)
        {
            if (input[i] % 5 == 0)
            {
                return true;
            }
        }
        return false;
    }

    public static int linearSearch(int[] input, int value)
    {
        for(int i = 0; i < input.length; i++)
        {
            if (input[i] ==  value)
            {
                return i;
            }
        }
        return -1;
    }

    public static int binarySearch(int[] input, int value)
    {
        int start = 0;
        int end = input.length - 1;

        while (start <= end)
        {
            int middle = (start + end) / 2;
            if (input[middle] == value)
            {
                return middle;
            }
            else if (value < input[middle])
            {
                end = middle - 1;
            }
            else if (value > input[middle])
            {
                start = middle + 1;
            }
        }
        return -1;
    }
}
