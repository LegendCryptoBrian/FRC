public class Car_milage {
    public static void main(String[] args){
        double[] milage = {13.2,31};
        System.out.println(calculation(milage[0],milage[1]));
    }
    static double calculation(double g, double m){
        double mile = g*m;
        mile = km_to_m(mile);
        return mile;
    }
    static double km_to_m( double m){
        return m*1.60934;
    }
}
