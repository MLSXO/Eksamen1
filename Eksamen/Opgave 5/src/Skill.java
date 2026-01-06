public class Skill {
    private String name;
    private int level;

    public Skill(String name, int level) {
        this.name = name;
        setLevel(level);
    }

    public String getName() {
        return name;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        if (level < 1) level = 1;
        if (level > 10) level = 10;
        this.level = level;
    }


    public String toString() {
        return name + ": " + level;
    }
}
