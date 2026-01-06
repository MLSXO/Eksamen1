public class Main {
    public static void main(String[] args) {
        Developer d1 = new Developer("Marcus");
        d1.addSkill(new Skill("Java", 7));
        d1.addSkill(new Skill("SQL", 5));

        Developer d2 = new Developer("Dorthe");
        d2.addSkill(new Skill("Java", 9));
        d2.addSkill(new Skill("Git", 6));



        Team team = new Team();
        team.addDeveloper(d1);
        team.addDeveloper(d2);

        team.printTeam();

        System.out.println("Best in Java: " + team.bestInSkill("Java").getName());
    }
}
