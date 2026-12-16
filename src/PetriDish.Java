public class PetriDish {

    private final String label;
    private final Microbe[] slots;
    private int count;
    private int tickNumber;

    public PetriDish(String label, int capacity) {

        if (label == null || label.isBlank()) {
            this.label = "dish";
        } else {
            this.label = label;
        }

        if (capacity >= 1 && capacity <= 100) {
            this.slots = new Microbe[capacity];
        } else {
            this.slots = new Microbe[10];
        }

        this.count = 0;
        this.tickNumber = 0;
    }

    public String getLabel() {
        return label;
    }

    public int getCount() {
        return count;
    }

    public int getTickNumber() {
        return tickNumber;
    }

    public int getCapacity() {
        return slots.length;
    }

    public boolean add(Microbe microbe) {

        if (microbe == null) {
            return false;
        }

        if (count >= slots.length) {
            return false;
        }

        slots[count] = microbe;
        count++;

        return true;
    }

    public Microbe get(int index) {

        if (index < 0 || index >= count) {
            return null;
        }

        return slots[index];
    }

    public void feedAll(int portion) {

        for (int i = 0; i < count; i++) {
            slots[i].eat(portion);
        }
    }

    public int tick() {

        tickNumber++;

        int before = count;

        // Step 1: All existing microbes live
        for (int i = 0; i < before; i++) {
            slots[i].live();
        }

        // Step 2: Existing microbes divide
        int divided = 0;

        for (int i = 0; i < before; i++) {

            Microbe daughter = slots[i].divide();

            if (daughter != null) {
                if (add(daughter)) {
                    divided++;
                }
            }
        }

        return divided;
    }

    public int countAlive() {

        int aliveCount = 0;

        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                aliveCount++;
            }
        }

        return aliveCount;
    }

    public Microbe strongest() {

        Microbe strongest = null;

        for (int i = 0; i < count; i++) {

            if (slots[i].isAlive()) {

                if (strongest == null ||
                        slots[i].getEnergy() > strongest.getEnergy()) {

                    strongest = slots[i];
                }
            }
        }

        return strongest;
    }

    public double averageEnergy() {
        int totalEnergy = 0;
        int aliveCount = 0;

        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                totalEnergy += slots[i].getEnergy();
                aliveCount++;
            }
        }

        if (aliveCount == 0) {
            return 0.0;
        }

        return (double) totalEnergy / aliveCount;
    }

    public int removeDead() {

        int removed = 0;

        for (int i = 0; i < count; i++) {

            if (!slots[i].isAlive()) {

                for (int j = i; j < count - 1; j++) {
                    slots[j] = slots[j + 1];
                }

                slots[count - 1] = null;
                count--;
                removed++;
                i--;
            }
        }

        return removed;
    }

    public void printReport() {
        System.out.println("===== " + label + " =====");
        System.out.println("Tick: " + tickNumber);
        System.out.println("Total microbes: " + count + " / " + slots.length);
        System.out.println("Alive microbes: " + countAlive());
        System.out.println("Average energy: "
                + String.format("%.1f", averageEnergy()));

        System.out.println("\nMicrobes:");

        for (int i = 0; i < count; i++) {
            System.out.println(slots[i]);
        }
    }

    @Override
    public String toString() {
        return label
                + ", microbes: " + count + " / " + slots.length
                + ", alive: " + countAlive()
                + ", average energy: "
                + String.format("%.1f", averageEnergy());
    }

}
