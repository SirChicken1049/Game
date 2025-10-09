public class Level {
    private  boolean goalReached;
    private  int points;

    // goalReached variable produces true when goal is reached
    public boolean goalReached(){
        return goalReached;
    }
    public void reachGoal(){
        goalReached = true;
    }

    // points variable gets set to an integer / number
    public int getPoints() {
        return points;
    }
    public void setPoints(int p){
        points = p;
    }
}
// repository save 2
