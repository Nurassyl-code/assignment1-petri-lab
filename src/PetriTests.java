
public class PetriTests {

    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS " + name);
        } else {
            failed++;
            System.out.println("FAIL " + name);
        }
    }

    public static void main(String[] args) {

        // NORMAL TESTS

        System.out.println("\n=== NORMAL TESTS ===");

        // Test 1: Create a valid microbe
        Microbe m1 = new Microbe("Bob", "E.coli", 80, 2.0);

        check("Test 1",
                m1.getName().equals("Bob")
                        && m1.getSpecies().equals("E.coli")
                        && m1.getEnergy() == 80
                        && m1.getSize() == 2.0);

        // Test 2: Divide a microbe
        Microbe parent = new Microbe("Tom", "E.coli", 90, 2.0);
        Microbe daughter = parent.divide();

        check("Test 2",
                daughter != null
                        && parent.getEnergy() == 45
                        && daughter.getEnergy() == 45
                        && daughter.getGeneration() == 2);

        // Test 3: Add a microbe to PetriDish
        PetriDish dish = new PetriDish("Test Dish", 5);
        Microbe testMicrobe = new Microbe("Sam", "E.coli", 70, 1.0);

        boolean added = dish.add(testMicrobe);

        check("Test 3",
                added && dish.getCount() == 1);



        // BOUNDARY TESTS

        System.out.println("\n=== BOUNDARY TESTS ===");

        // Test 4: Energy cannot exceed 100
        Microbe strong = new Microbe("Alex", "E.coli", 90, 1.0);
        strong.eat(20);

        check("Test 4", strong.getEnergy() == 100);

        // Test 5: Microbe can divide with exactly 80 energy
        Microbe ready = new Microbe("Ready", "E.coli", 80, 1.0);

        check("Test 5", ready.canDivide());

        // Test 6: Minimum valid size is 0.5
        Microbe small = new Microbe("Small", "E.coli", 50, 1.0);
        boolean sizeChanged = small.setSize(0.5);

        check("Test 6",
                sizeChanged && small.getSize() == 0.5);



        // INVALID TESTS

        System.out.println("\n=== INVALID TESTS ===");

        // Test 7: Invalid constructor values
        Microbe invalid = new Microbe("", "", 150, -5);

        check("Test 7",
                invalid.getName().equals("microbe")
                        && invalid.getSpecies().equals("unknown")
                        && invalid.getEnergy() == 50
                        && invalid.getSize() == 1.0);

        // Test 8: Negative food
        Microbe hungry = new Microbe("Hungry", "E.coli", 50, 1.0);
        boolean result = hungry.eat(-10);

        check("Test 8",
                !result && hungry.getEnergy() == 50);

        // Test 9: Cannot add null
        PetriDish invalidDish = new PetriDish("Invalid Dish", 5);
        boolean nullAdded = invalidDish.add(null);

        check("Test 9",
                !nullAdded && invalidDish.getCount() == 0);

        // Test 10: NaN is not a valid size
        Microbe invalidSize = new Microbe("Max", "E.coli", 50, 1.0);
        boolean changed = invalidSize.setSize(Double.NaN);

        check("Test 10",
                !changed && invalidSize.getSize() == 1.0);



        // ADDITIONAL TEST

        System.out.println("\n=== ADDITIONAL TEST ===");

        // Test 11: Remove dead microbes
        PetriDish cleanDish = new PetriDish("Clean Dish", 5);

        Microbe alive = new Microbe("Alive", "E.coli", 80, 1.0);
        Microbe dead = new Microbe("Dead", "E.coli", 1, 1.0);

        cleanDish.add(alive);
        cleanDish.add(dead);

        dead.live();

        int removed = cleanDish.removeDead();

        check("Test 11",
                removed == 1 && cleanDish.getCount() == 1);


        // FINAL RESULTS

        System.out.println("\n========================");
        System.out.println("Tests passed: " + passed);
        System.out.println("Tests failed: " + failed);
        System.out.println("========================");
    }
}
