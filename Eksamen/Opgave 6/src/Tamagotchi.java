public class Tamagotchi {
    private String name;
    private int hunger;
    private int energy;
    private int happiness;
    private int money;

    public Tamagotchi(String name, int hunger, int energy, int happiness) {
        this.name = name;
        this.hunger = hunger;
        this.energy = energy;
        this.happiness = happiness;
        this.money = 0;
    }

    public String getName() { return name; }
    public int getHunger() { return hunger; }
    public int getEnergy() { return energy; }
    public int getHappiness() { return happiness; }
    public int getMoney() { return money; }

    public void performActivity(Activity activity, int amount) {
        switch(activity) {
            case FEED:
                hunger -= 10 * amount;
                if (hunger < 0) hunger = 0;

                happiness += 2 * amount;
                if (happiness > 100) happiness = 100;
                break;

            case PLAY:
                happiness += 5 * amount;
                if (happiness > 100) happiness = 100;

                energy -= 3 * amount;
                if (energy < 0) energy = 0;

                hunger += 2 * amount;
                if (hunger > 100) hunger = 100;
                break;

            case SLEEP:
                energy += 10 * amount;
                if (energy > 100) energy = 100;

                hunger += 5 * amount;
                if (hunger > 100) hunger = 100;
                break;

            case WORK:
                money += 20 * amount;

                energy -= 5 * amount;
                if (energy < 0) energy = 0;

                hunger += 5 * amount;
                if (hunger > 100) hunger = 100;

                happiness -= 3 * amount;
                if (happiness < 0) happiness = 0;
                break;
        }
    }


    public String getStatus() {
        return name + " | Sult: " + hunger + " | Energi: " + energy +
                " | Glæde: " + happiness + " | Penge: " + money;
    }
}
