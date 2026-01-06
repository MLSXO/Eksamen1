public interface Sauna {
    String getName();
    String getType();
    void addTemperature(int degrees);
    double calculateDailyCost();
}
