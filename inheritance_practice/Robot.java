package inheritance_practice;

public class Robot {
    private String team_name;
    private int team_num;
    public void set_name(String name){
        team_name = name;
    }
    public void set_num(int num){
        team_num = num;
    }
    public String get_name(){
        return(team_name);
    }
    public int get_num(){
        return(team_num);
    }
}
