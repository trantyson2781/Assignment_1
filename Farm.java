// =========================
// 2) Farm Class Definition
// =========================

/**
 * Manages all farm operations, including holding monsters,
 * tracking coins, and handling buying, selling, and raising.
 * Implements AutoCloseable for the final cleanup operation.
 */
import java.util.*;

public class Farm {
    // TODO: Define the necessary attributes for the farm, e.g., coins, capacity and list of mosnters
    int coins;
    int capacity;
    int currentMonster;
    Map<Integer,List<Monster>> monsterMap = new HashMap<>() ;
    // Static arrays to hold monster properties for easy access
    private static final int[] PURCHASE_PRICES =new int[]{5, 20, 84};
    private static final int[] INITIAL_WEIGHTS =new int[]{1, 2, 4};
    private static final int[] SELLING_PRICES = new int[]{1, 4, 6};

    /**
     * Constructs a Farm with initial gold and capacity.
     *
     * @param initialCoins    the starting amount of gold coins
     * @param initialCapacity the maximum number of monsters the farm can hold
     */
    public Farm(int initialCoins, int initialCapacity) {
        // TODO: Initialize the farm's attributes.
        coins = initialCoins;
        capacity = initialCapacity;
        currentMonster = 0;
        monsterMap = new HashMap<>();
    }

    /**
     * Buys a specified number of monsters of a certain type.
     * This operation is only valid if there are enough coins and capacity.
     *
     * @param type            the type of monster to buy
     * @param count           the number of monsters to buy
     * @param dailyWeightGain the daily weight gain for these new monsters
     */
    public void buyMonster(int type, int count, int dailyWeightGain) {
        // TODO: Implement the logic for buying monsters.
        // 1. Define monster prices and initial weights.
        int price = PURCHASE_PRICES[type];
        int initial_weight = INITIAL_WEIGHTS[type];        
        // 2. Check if the purchase is valid (cost <= coins and current_monsters + count <= capacity).
        if (coins < price*count || currentMonster + count > capacity) {
            System.out.println("Purchase is not valid");
        }
        // 3. If valid, update coins, and add the new monsters to your collection.
        else {
            coins -= price*count;
            currentMonster += count;
            List<Monster> monsters = monsterMap.getOrDefault(type, new ArrayList<>());
            for (int i = 0; i < count; i++) {
                monsters.add(new Monster(type, initial_weight, dailyWeightGain));
            }
            monsterMap.put(type, monsters);
        }

    }

    /**
     * Sells a specified number of monsters of a certain type.
     * This operation sells the heaviest monsters of that type first.
     *
     * @param type  the type of monster to sell
     * @param count the number of monsters to sell
     */
    public void sellMonster(int type, int count) {
        // TODO: Implement the logic for selling monsters.
        // 1. Count how many monsters of the specified 'type' you have.
        List<Monster> monsters = monsterMap.get(type);
        // 2. Check if the sale is valid (farm_has >= count).
        if (monsters.size() < count) {
            System.out.println("Sale is not valid");
        }
        // 3. If valid:
        else {
        for (int i = 0; i < count; i++) {
            int maxIndex = 0;
            for (int j = 1; j < monsters.size(); j++) {
                if (monsters.get(j).weight > monsters.get(maxIndex).weight) {
                    maxIndex = j;
                }
            }
            Monster m = monsters.remove(maxIndex);
            coins += SELLING_PRICES[type] * m.weight;
            currentMonster--;
        }

        if (monsters.isEmpty()) {
            monsterMap.remove(type);
        }
        
        
        }
        //    a. Find all monsters of the specified 'type'.
        //    b. Sort them by weight in descending order. A stable O(n log n) sort is required by the rubric.
        //    c. Sell the top 'count' monsters from the sorted list.
        //    d. Update coins and remove the sold monsters from the farm.
    }

    /**
     * Raises all monsters currently on the farm for a given number of days.
     *
     * @param days the number of days to raise all monsters
     */
    public void raiseMonster(int days) {
        // TODO: Implement the logic for raising all monsters.
        if (days == 0) return;
        for (List<Monster> monsters : monsterMap.values()) {
            for (Monster m : monsters) {
                m.raise(days);
            }
            }
        }
        // Iterate through all monsters in the farm and call their 'raise(days)' method.
        

    /**
     * Gets the current amount of gold coins.
     *
     * @return the number of coins
     */
    public int getCoins() {
        // TODO: Return the current number of coins.
        return coins; // Placeholder
    }

    /**
     * Gets the remaining capacity of the farm.
     *
     * @return the remaining capacity
     */
    public int getRemainingCapacity() {
        // TODO: Return the difference between max capacity and current number of monsters.
        return capacity - currentMonster; // Placeholder
    }

    /**
     * Implement the close() method for cleanup.
     * This method sells all remaining monsters on the farm.
     */
    public void close() {
        // TODO: Implement the cleanup logic.
        for (Map.Entry<Integer, List<Monster>> entry : monsterMap.entrySet()) {
            int type = entry.getKey();
            List<Monster> monsters = entry.getValue();
            while (!monsters.isEmpty()) {
                Monster m = monsters.remove(0); // Remove heaviest
                coins += SELLING_PRICES[type] * m.weight;
                currentMonster--;
                System.out.println("DEBUG: Closing type " + type + ", weight " + m.weight +
                               ", coins now " + coins +
                               ", remaining monsters " + currentMonster);
                
                System.out.flush();
        }
    }
    monsterMap.clear();
    currentMonster = 0; 
            }
            

    

        // 1. Sell ALL remaining monsters, regardless of type.
        // 2. The problem description implies selling heaviest first, so a general sort might be needed.
        // 3. Update coins.
        // 4. After selling, the final state (coins and capacity) will be printed in the main loop.
    }

