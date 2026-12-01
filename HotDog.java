/**
 * Prints every possible Bratty Buns hot dog combination and its price.
 */
public class HotDog {
    /**
     * Prints the menu and returns the number of combinations printed.
     *
     * @return the number of hot dog combinations
     */
    public long printMenu() {
        // Store the topping names and prices in matching positions.
        String[] toppings = {
            "Ketchup",
            "Mustard",
            "Chopped Onions",
            "Tomato Wedge",
            "Sweet Relish",
            "Sport Peppers",
            "Sauerkraut"
        };
        int[] prices = {15, 17, 20, 25, 30, 35, 45};

        // Store the choices for one possible combination.
        int[] choices = new int[7];
        long count = 0;

        // Group the menu items by how many toppings they have.
        for (int toppingCount = 0; toppingCount <= 7; toppingCount++) {
            // Try both choices for ketchup: 0 means no, 1 means yes.
            for (choices[0] = 0; choices[0] <= 1; choices[0]++) {
                // Try both choices for mustard.
                for (choices[1] = 0; choices[1] <= 1; choices[1]++) {
                    // Try both choices for chopped onions.
                    for (choices[2] = 0; choices[2] <= 1; choices[2]++) {
                        // Try both choices for tomato wedge.
                        for (choices[3] = 0; choices[3] <= 1; choices[3]++) {
                            // Try both choices for sweet relish.
                            for (choices[4] = 0; choices[4] <= 1; choices[4]++) {
                                // Try both choices for sport peppers.
                                for (choices[5] = 0; choices[5] <= 1; choices[5]++) {
                                    // Try both choices for sauerkraut.
                                    for (choices[6] = 0; choices[6] <= 1; choices[6]++) {
                                        // Count how many toppings this combination has.
                                        int selectedCount = 0;
                                        for (int choice : choices) {
                                            selectedCount += choice;
                                        }

                                        // Print only combinations in the current group.
                                        if (selectedCount == toppingCount) {
                                            int totalCents = 99;
                                            StringBuilder description =
                                                    new StringBuilder("Dog in Bun");
                                            boolean firstTopping = true;

                                            // Add each selected topping and its price.
                                            for (int i = 0; i < choices.length; i++) {
                                                if (choices[i] == 1) {
                                                    totalCents += prices[i];

                                                    // Add the separator before the topping name.
                                                    if (firstTopping) {
                                                        description.append(" with ");
                                                        firstTopping = false;
                                                    } else {
                                                        description.append(", ");
                                                    }

                                                    // Add the topping name.
                                                    description.append(toppings[i]);
                                                }
                                            }

                                            // Print this item and its price in dollars.
                                            System.out.printf(
                                                    "%d %s $%d.%02d%n",
                                                    count,
                                                    description,
                                                    totalCents / 100,
                                                    totalCents % 100
                                            );

                                            // Count the item that was just printed.
                                            count++;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // Return the number of combinations printed.
        return count;
    }

    /**
     * Runs the menu program and checks that it printed 128 combinations.
     *
     * @param args command-line arguments; not used
     */
    public static void main(String[] args) {
        // Create the hot dog object and print its menu.
        HotDog obj = new HotDog();
        long count = obj.printMenu();

        // Check that all 128 combinations were printed.
        assert count == 128;
    }
}