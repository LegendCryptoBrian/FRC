public class Robot {
    public String team_name;
    public int team_num;
    private int balls_scored;
    private int climb_level;
    private int points;

    public Robot(){
        points = 0;
    }

    public void setBalls(int a){
        balls_scored = a;
    }
    public void setHeight(int b){
        climb_level = b;
    }
    public int points_scored(){
        points = balls_scored+climb_level;
        return points;
    }
    
}
