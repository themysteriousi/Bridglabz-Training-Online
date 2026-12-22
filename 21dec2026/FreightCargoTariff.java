public class FreightCargoTariff {
    public static void main(String[] args) {
        char zone = 'E';
        double weightKg = 60.0;
        boolean isHazardous = true;
        boolean isPriority = true;

        double zoneRate = getZoneRate(zone);
        double baseCharge = weightKg * zoneRate;
        double heavyFee = (weightKg > 50.0) ? baseCharge * 0.10 : 0.0;
        double hazardFee = isHazardous ? 500.0 : 0.0;
        double combined = baseCharge + heavyFee + hazardFee;
        double finalTotal = isPriority ? combined * 1.25 : combined;

        System.out.printf("%-18s: Rs %.2f%n", "Zone Base Charge", baseCharge);
        System.out.printf("%-18s: Rs %.2f%n", "Heavy Fee (10%)", heavyFee);
        System.out.printf("%-18s: Rs %.2f%n", "Hazard Escort Fee", hazardFee);
        System.out.printf("%-18s: Rs %.2f%n",
            isPriority ? "Priority Total" : "Standard Total", finalTotal);
    }

    private static double getZoneRate(char zone) {
        switch (Character.toUpperCase(zone)) {
            case 'N': return 12.0;
            case 'S': return 15.0;
            case 'E': return 18.0;
            case 'W': return 14.0;
            default: throw new IllegalArgumentException("Unknown zone: " + zone);
        }
    }
}
