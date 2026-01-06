public class Main {
    public static void main(String[] args) {

        SaunaVillage village = new SaunaVillage();
        village.loadFromCSV("sauna_data.csv");

        village.printReport();

        System.out.println("Gennemsnit wood: " + village.getAverageCost("wood"));
        System.out.println("Gennemsnit electric: " + village.getAverageCost("electric"));

        System.out.println("Dyreste sauna: " + village.getMostExpensive().getName());
        System.out.println("Billigste sauna: " + village.getCheapest().getName());
    }
}
