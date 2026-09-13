public class Main {
    public static void main(String[] args){
        Robot margie = new Robot();
        margie.team_name = "Citrus Circuts";
        margie.team_num = 1678;
        margie.setBalls(20);
        margie.setHeight(15);
        
        Robot bob = new Robot();
        bob.team_name = "Bob";
        bob.team_num = 6767;
        bob.setBalls(2);
        bob.setHeight(2);
        //margie
        System.out.println(margie.team_name);
        System.out.println(margie.team_num);
        System.out.println(margie.points_scored());
        //bob
        System.out.println(bob.team_name);
        System.out.println(bob.team_num);
        System.out.println(bob.points_scored());

    }
}
