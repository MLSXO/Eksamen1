import java.util.ArrayList;

public class ElectricSauna implements Sauna {

    private String name;
    private ArrayList<Integer> temperatures = new ArrayList<>();

    public ElectricSauna(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return "electric";
    }

    public void addTemperature(int degrees) {
        temperatures.add(degrees);
    }

    public double calculateDailyCost() {
        double cost = 0;
        for (int temp : temperatures) {
            if (temp > 50) {
                cost += 8;
                if (temp > 70) {
                    cost += (temp - 70) * 2;
                }
            }
        }
        return cost;
    }
}
