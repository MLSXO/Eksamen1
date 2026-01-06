import java.util.ArrayList;

public class Developer {
    private String name;
    private ArrayList<Skill> skills;

    public Developer(String name) {
        this.name = name;
        this.skills = new ArrayList<>();
    }

    public Developer (String name, ArrayList<Skill> skills) {
        this.name = name;
        this.skills = skills;
    }

    public String getName() {
        return name;
    }

    public ArrayList<Skill> getSkills() {
        return skills;
    }


    public void addSkill(Skill skill) {
        for (Skill s : skills) {
            if (s.getName().equalsIgnoreCase(skill.getName())) {
                s.setLevel(skill.getLevel());
                return;
            }
        }
        skills.add(skill);
    }


    public void printSkills() {
        System.out.print(name + " - ");
        for (Skill s : skills) {
            System.out.print(s + " | ");
        }
        System.out.println();
    }
}
