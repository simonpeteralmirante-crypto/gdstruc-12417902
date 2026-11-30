public class SimpleHashTable
{
    private StoredPlayer[] hashTable;

    public SimpleHashTable()
    {
        hashTable = new StoredPlayer[10];
    }

    private int hashKey(String key)
    {
        return key.length() % hashTable.length;
    }

    public void put(String key, Player value)
    {
        int hashedKey = hashKey(key);

        if (isOccupied(hashedKey))
        {
            int stoppingIndex = hashedKey;

            if (hashedKey == hashTable.length - 1)
            {
                hashedKey = 0;
            }
            else
            {
                hashedKey++;
            }

            while (isOccupied(hashedKey) && hashedKey != stoppingIndex)
            {
                hashedKey = (hashedKey + 1) % hashTable.length;
            }
        }

        if (isOccupied(hashedKey))
        {
            System.out.println("Sorry there is an element at position " + hashedKey);
        }
        else
        {
            hashTable[hashedKey] = new StoredPlayer(key, value);
        }
    }

    public Player get(String key)
    {
        int hashedKey = findKey(key);
        if (hashedKey == -1)
        {
            return null;
        }

        return hashTable[hashedKey].value;
    }

    public Player remove(String key)
    {
        int hashedKey = findKey(key);
        if (hashedKey == -1)
        {
            return null;
        }

        Player player = hashTable[hashedKey].value;
        hashTable[hashedKey] = null;

        StoredPlayer[] oldHashTable = hashTable;
        hashTable = new StoredPlayer[oldHashTable.length];
        for (int i = 0; i < oldHashTable.length; i++)
        {
            if (oldHashTable[i] != null)
            {
                put(oldHashTable[i].key, oldHashTable[i].value);
            }
        }

        return player;
    }

    private int findKey(String key)
    {
        int hashedKey = hashKey(key);

        if (hashTable[hashedKey] != null && hashTable[hashedKey].key.equals(key))
        {
            return hashedKey;
        }

        int stoppingIndex = hashedKey;

        if (hashedKey == hashTable.length - 1)
        {
            hashedKey = 0;
        }
        else
        {
            hashedKey++;
        }
        while (hashedKey != stoppingIndex && hashTable[hashedKey] != null && !hashTable[hashedKey].key.equals(key))
        {
            hashedKey = (hashedKey + 1) % hashTable.length;
        }

        if (hashTable[hashedKey] != null && hashTable[hashedKey].key.equals(key))
        {
            return hashedKey;
        }
        return -1;
    }

    public void printHashTable()
    {
        for (int i = 0; i < hashTable.length; i++)
        {
            if (hashTable[i] != null)
            {
                System.out.println("Element " + i + " " + hashTable[i].value);
            }
            else
            {
                System.out.println("Element " + i + " null");
            }
        }
    }

    private boolean isOccupied(int index)
    {
        return hashTable[index] != null;
    }
}