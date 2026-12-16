
public class Main {

    public static void main(String[] args) {

        // Create Petri Dish
        PetriDish dish = new PetriDish("My Petri Dish", 50);

        // Create microbes
        Microbe m1 = new Microbe("Nurasyl", "E.coli", 90, 1.0);
        Microbe m2 = new Microbe("Bob", "E.coli", 70, 1.5);
        Microbe m3 = new Microbe("Tom", "Salmonella", 85, 2.0);
        Microbe m4 = new Microbe("Max", "Salmonella", 60, 1.0);
        Microbe m5 = new Microbe("Alex", "E.coli", 1, 1.5);

        // Add microbes to dish
        dish.add(m1);
        dish.add(m2);
        dish.add(m3);
        dish.add(m4);
        dish.add(m5);

        // Invalid microbe test
        System.out.println("\n=== INVALID MICROBE TEST ===");

        Microbe invalid = new Microbe("", "E.coli", 500, -3);
        System.out.println(invalid);

        // Start simulation
        System.out.println("\n=== STARTING SIMULATION ===");

        for (int i = 0; i < 8; i++) {

            System.out.println("\n========== TICK " + (i + 1) + " ==========");

            // Feed microbes on tick 3
            if (i == 2) {
                dish.feedAll(30);
                System.out.println("All microbes were fed!");
            }

            int divided = dish.tick();

            System.out.println("New microbes: " + divided);

            dish.printReport();
        }

        // Remove dead microbes
        System.out.println("\n=== REMOVING DEAD MICROBES ===");

        int removed = dish.removeDead();

        System.out.println("Removed microbes: " + removed);

        // Final results
        System.out.println("\n=== FINAL RESULTS ===");

        System.out.println(dish);

        System.out.println("Strongest microbe: " + dish.strongest());

        System.out.println("Average energy: "
                + String.format("%.1f", dish.averageEnergy()));
    }
}
