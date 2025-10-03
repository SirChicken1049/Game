public class Game {
    public Game() {
        levelOne = new Level();
        levelTwo = new Level();
        levelThree = new Level();
    }
    private Level levelOne;
    private Level levelTwo;
    private Level levelThree;
    private boolean bonus;

    public Level getLevel(int i){
        if (i == 1) return levelOne;
        if (i == 2) return levelTwo;
        if (i == 3) return levelThree;
        return null;
    }

    public boolean isBonus() {
        return bonus;
    }
    public void makeBonus() {
        bonus = true;
    }
}
