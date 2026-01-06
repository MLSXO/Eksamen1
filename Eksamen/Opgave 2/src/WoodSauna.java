import java.util.ArrayList;

public class WoodSauna implements Sauna {

    private String name;
    private ArrayList<Integer> temperatures = new ArrayList<>();

    public WoodSauna(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return "wood";
    }

    public void addTemperature(int degrees) {
        temperatures.add(degrees);
    }

    public double calculateDailyCost() {
        double cost = 0;
        for (int temp : temperatures) {
            if (temp > 50) {
                cost += 12;
            }
        }
        return cost;
    }
}
