package inheritance_practice;

public class Main {
    public static void main(String[] args){
        Margie bob = new Margie();
        bob.set_name("Name");
        bob.set_num(6767);
        bob.set_angle(50.25);
        bob.set_speed(50.25);
        System.out.println(bob.get_name());
        System.out.println(bob.get_num());
        System.out.println(bob.get_angle());
        System.out.println(bob.get_speed());
        
    }
}
