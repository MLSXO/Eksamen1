public class Main {
    public static void main(String[] args) {
        TamagotchiCenter center = new TamagotchiCenter();

        center.addTamagotchi(new Tamagotchi("A", 30, 70, 70));
        center.addTamagotchi(new Tamagotchi("B", 50, 60, 80));
        center.addTamagotchi(new Tamagotchi("C", 20, 90, 60));

        center.performActivityOn("A", Activity.FEED, 2);
        center.performActivityOn("B", Activity.PLAY, 3);
        center.performActivityOn("C", Activity.WORK, 6);
        center.performActivityOn("A", Activity.SLEEP, 5);


        center.printAllStatus();


        System.out.println("Mest glad: " + center.mostHappy().getName());
        System.out.println("Mest sulten: " + center.mostHungry().getName());
        System.out.println("Gennemsnitlig glæde: " + center.averageHappiness());
    }
}
