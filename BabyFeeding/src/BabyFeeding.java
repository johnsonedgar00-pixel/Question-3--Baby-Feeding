public class BabyFeeding {
    public static void main(String[] args) {
        // Given data
        double cupSize = 0.5; // liters
        double porridgePerFeeding = 0.5 * cupSize; // half cup = 0.25 liters
        double milkPerFeeding = cupSize; // full cup = 0.5 liters
        
        double totalPorridge = 2.0; // liters
        double totalMilk = 2.0; // liters
        
        int intervalPorridge = 45; // minutes
        int intervalMilk = 30; // minutes
        
        // Calculate number of feedings
        int numPorridgeFeedings = (int) (totalPorridge / porridgePerFeeding);
        int numMilkFeedings = (int) (totalMilk / milkPerFeeding);
        
        // Calculate time for last feeding for each type
        int timePorridge = (numPorridgeFeedings > 0) ? (numPorridgeFeedings - 1) * intervalPorridge : 0;
        int timeMilk = (numMilkFeedings > 0) ? (numMilkFeedings - 1) * intervalMilk : 0;
        
        // Total time is the maximum of the two
        int totalTime = Math.max(timePorridge, timeMilk);
        
        System.out.println("Time to finish both porridge and milk: " + totalTime + " minutes");
    }
}