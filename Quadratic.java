public class Quadratic {
    public static void main(String[] args){
        int a = 1;
        int b = 3;
        int c = 5;
        int discrim = (b*b -(4*a*c));
        if (discrim < 0){
            System.out.println("no roots");
        }else if (discrim == 0){
            System.out.println("one root");
        }else{
            System.out.println("two roots");
        }

        if (a < 0){
            System.out.println("Opens Down");
        }else{
            if (a > 0){
            System.out.println("Opens Up");
        }
        }
    }
}
