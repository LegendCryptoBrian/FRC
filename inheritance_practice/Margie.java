package inheritance_practice;

public class Margie extends Robot{
    private double shooter_speed;
    private double hood_angle;
    public void set_speed(double speed){
        shooter_speed = speed;
    }
    public void set_angle(double angle){
        hood_angle = angle;
    }
    public double get_speed(){
        return(shooter_speed);
    }
    public double get_angle(){
        return(hood_angle);
    }
}
