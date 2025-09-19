// =========================
// 1) Monster Class Definition
// =========================

/**
 * Represents a node in the farm, i.e., a single monster.
 * It stores all attributes related to a monster.
 */
public class Monster {
    int type;
    int weight;
    int dailyWeightGain;
 
    // TODO: Define the attributes for a monster.
    // Example attributes:
    // int type;
    // int weight;
    // int dailyWeightGain;

    /**
     * Constructs a Monster with the specified parameters.
     *
     * @param type            the type of the monster (0, 1, or 2)
     * @param initialWeight   the initial weight of the monster upon purchase
     * @param dailyWeightGain the specified daily weight gain
     */
    public Monster(int type, int initialWeight, int dailyWeightGain) {
        // TODO: Initialize the monster's attributes.
        this.type = type;
        this.weight = initialWeight;
        this.dailyWeightGain = dailyWeightGain;
        
    }

    /**
     * Increases the monster's weight based on the number of days it is raised.
     *
     * @param days the number of days to raise the monster
     */
    public void raise(int days) {
        this.weight += this.dailyWeightGain*days;
        // TODO: Implement the logic to update the monster's weight.
    }
}