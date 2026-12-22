public class RoadTripFuelEstimator {
    public static void main(String[] args) {
        double distanceKm = 240.0;
        double mileageKmPerLiter = 16.0;
        double petrolPricePerLiter = 96.00;
        int friends = 4;

        double fuelNeeded = distanceKm / mileageKmPerLiter;
        double totalFuelCost = fuelNeeded * petrolPricePerLiter;
        double sharePerHead = totalFuelCost / friends;

        System.out.printf("%-15s: %.2f L%n", "Fuel Needed", fuelNeeded);
        System.out.printf("%-15s: Rs %.2f%n", "Total Fuel Cost", totalFuelCost);
        System.out.printf("%-15s: Rs %.2f%n", "Share Per Head", sharePerHead);
    }
}
