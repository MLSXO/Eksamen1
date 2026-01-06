import java.util.ArrayList;
import java.util.List;

public class TamagotchiCenter {
    private List<Tamagotchi> tamagotchis = new ArrayList<>();

    public void addTamagotchi(Tamagotchi t) { tamagotchis.add(t); }

    public void removeTamagotchi(String name) {
        Tamagotchi pet = findByName(name);
        if (pet != null) {
            tamagotchis.remove(pet);
        }
    }

    public Tamagotchi findByName(String name) {
        for(Tamagotchi t : tamagotchis)
            if(t.getName().equals(name)) return t;
        return null;
    }


    public void performActivityOn(String name, Activity activity, int amount) {
        Tamagotchi t = findByName(name);
        if(t != null) t.performActivity(activity, amount);
    }

    public void printAllStatus() {
        for(Tamagotchi t : tamagotchis) System.out.println(t.getStatus());
        System.out.println();
    }

    public Tamagotchi mostHappy() {
        Tamagotchi best = null;
        for(Tamagotchi t : tamagotchis)
            if(best == null || t.getHappiness() > best.getHappiness()) best = t;
        return best;
    }

    public Tamagotchi mostHungry() {
        Tamagotchi hungriest = null;
        for(Tamagotchi t : tamagotchis)
            if(hungriest == null || t.getHunger() > hungriest.getHunger()) hungriest = t;
        return hungriest;
    }

    public double averageHappiness() {
        if(tamagotchis.isEmpty()) return 0;
        int total = 0;
        for(Tamagotchi t : tamagotchis) total += t.getHappiness();
        return (double) total / tamagotchis.size();
    }
}
