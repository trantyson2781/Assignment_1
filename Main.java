// ===================================
// Main Method for Parsing Input
// ===================================

/**
 * Main method to read inputs and drive the farm simulation.
 * You should not need to modify this method.
 * It handles the input parsing and calls the appropriate methods in the Farm class.
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read initial farm state
        int initialCoins = scanner.nextInt();
        int capacity = scanner.nextInt();

        Farm farm = new Farm(initialCoins, capacity);

        while(true) {
            int operationType = scanner.nextInt();
            int param1 = scanner.nextInt();
            int param2 = scanner.nextInt();
            int param3 = scanner.nextInt();

            switch (operationType) {
                case 0: // Buy
                    farm.buyMonster(param1, param2, param3);
                    System.out.println(farm.getCoins() + " " + farm.getRemainingCapacity());
                    break;

                case 1: // Sell
                    farm.sellMonster(param1, param2);
                    System.out.println(farm.getCoins() + " " + farm.getRemainingCapacity());
                    break;

                case 2: // Raise
                    farm.raiseMonster(param1); // param1 is 'days' for this operation
                    System.out.println(farm.getCoins() + " " + farm.getRemainingCapacity());
                    break;

                case 3: // Cleanup
                    farm.close(); // Perform final sell-off
                    System.out.println(farm.getCoins() + " " + farm.getRemainingCapacity());
                    return;

                default:
                    // As per the problem, assume valid command inputs.
                    break;
            }
        }
    }
}