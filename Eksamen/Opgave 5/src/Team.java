import java.util.ArrayList;

public class Team {
    private ArrayList<Developer> developers;

    public Team() {
        developers = new ArrayList<>();
    }

    public void addDeveloper(Developer dev) {
        developers.add(dev);
    }

    public void removeDeveloper(String name) {
        developers.removeIf(dev -> dev.getName().equalsIgnoreCase(name));
    }

    public Developer findDeveloper(String name) {
        for (Developer dev : developers) {
            if (dev.getName().equalsIgnoreCase(name)) return dev;
        }
        return null;
    }

    public void printTeam() {
        for (Developer dev : developers) {
            dev.printSkills();
        }
    }

    public Developer bestInSkill(String skillName) {
        Developer best = null;
        int highest = 0;
        for (Developer dev : developers) {
            for (Skill s : dev.getSkills()) {
                if (s.getName().equalsIgnoreCase(skillName) && s.getLevel() > highest) {
                    highest = s.getLevel();
                    best = dev;
                }
            }
        }
        return best;
    }

    public ArrayList<Developer> filterBySkills(ArrayList<Skill> minSkills) {
        ArrayList<Developer> result = new ArrayList<>();
        for (Developer dev : developers) {
            boolean matches = true;
            for (Skill min : minSkills) {
                boolean hasSkill = false;
                for (Skill s : dev.getSkills()) {
                    if (s.getName().equalsIgnoreCase(min.getName()) && s.getLevel() >= min.getLevel()) {
                        hasSkill = true;
                        break;
                    }
                }
                if (!hasSkill) {
                    matches = false;
                    break;
                }
            }
            if (matches) result.add(dev);
        }
        return result;
    }
}
