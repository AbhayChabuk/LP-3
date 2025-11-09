import java.util.Arrays;
import java.util.Comparator;

public class DAA_FractionalKnapSack {
    static class Item {
        int value;
        int weight;
        double ratio;

        public Item(int value, int weight) {
            this.value = value;
            this.weight = weight;
            this.ratio = (double) value / weight;
        }
    }

    public static double getMaxValue(Item[] items, int capacity) {

        Arrays.sort(items, new Comparator<Item>() {
            @Override
            public int compare(Item o1, Item o2) {
                if (o2.ratio > o1.ratio)
                    return 1;
                if (o2.ratio < o1.ratio)
                    return -1;
                return 0;
            }
        });

        int currentWeight = 0;
        double finalValue = 0.0;

        for (Item item : items) {
            if (currentWeight + item.weight <= capacity) {
                currentWeight += item.weight;
                finalValue += item.value;
            } else {
                int remainingCapacity = capacity - currentWeight;

                double fraction = (double) remainingCapacity / item.weight;

                finalValue += item.value * fraction;

                break;
            }
        }

        return finalValue;
    }

    public static void main(String[] args) {
        Item[] items = {
                new Item(60, 10),
                new Item(100, 20),
                new Item(120, 30)
        };
        int knapsackCapacity = 50; // W

        double maxValue = getMaxValue(items, knapsackCapacity);

        System.out.println("Maximum value in Knapsack for capacity " + knapsackCapacity + " is: "
                + String.format("%.2f", maxValue));

        System.out.println("\nTime Complexity: O(n log n) due to sorting");
        System.out.println("Space Complexity: O(1) (if sorting is in-place) or O(n) for storing items/ratios.");
    }
}