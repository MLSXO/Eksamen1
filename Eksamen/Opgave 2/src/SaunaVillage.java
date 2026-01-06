import java.io.*;
import java.util.ArrayList;

public class SaunaVillage {

    private ArrayList<Sauna> saunas = new ArrayList<>();

    public void loadFromCSV(String filename) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            br.readLine();
            String line;

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                String name = parts[2];
                String type = parts[3];
                int temp = Integer.parseInt(parts[1]);

                Sauna sauna = findSauna(name);
                if (sauna == null) {
                    if (type.equalsIgnoreCase("wood")) {
                        sauna = new WoodSauna(name);
                    } else if (type.equalsIgnoreCase("electric")) {
                        sauna = new ElectricSauna(name);
                    } else {
                        System.out.println("Ukendt sauna-type for " + name + ": " + type);
                        continue;
                    }
                    saunas.add(sauna);
                }

                sauna.addTemperature(temp);
            }

        } catch (IOException e) {
            System.out.println("Fejl ved læsning af fil: " + e.getMessage());
        }
    }

    private Sauna findSauna(String name) {
        for (Sauna s : saunas) {
            if (s.getName().equals(name)) return s;
        }
        return null;
    }

    public void printReport() {
        for (Sauna s : saunas) {
            System.out.println(s.getName() + ": " + s.calculateDailyCost() + " kr");
        }
    }

    public double getAverageCost(String type) {
        double sum = 0;
        int count = 0;
        for (Sauna s : saunas) {
            if (s.getType().equalsIgnoreCase(type)) {
                sum += s.calculateDailyCost();
                count++;
            }
        }
        return count == 0 ? 0 : sum / count;
    }

    public Sauna getMostExpensive() {
        Sauna max = saunas.get(0);
        for (Sauna s : saunas) {
            if (s.calculateDailyCost() > max.calculateDailyCost()) {
                max = s;
            }
        }
        return max;
    }

    public Sauna getCheapest() {
        Sauna min = saunas.get(0);
        for (Sauna s : saunas) {
            if (s.calculateDailyCost() < min.calculateDailyCost()) {
                min = s;
            }
        }
        return min;
    }
}
