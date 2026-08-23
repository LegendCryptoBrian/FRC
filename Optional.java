public class Optional {
    public static void main(String[] args){
        // trapezoid
        double A = 16;
        double B = 7;
        double Height = 8;
        double Area = ((A + B)/2)*Height;
        System.out.println("Trapezoid");
        System.out.println(Area);
        //time
        int time = 1678;
        int seconds = time%60;
        int mintues = (time - seconds)/60;
        System.out.println("Time");
        System.out.println(mintues);
        System.out.println(seconds);
        //intercept
        int m = 2;
        int b = 4;
        int yint = m*0 + b;
        int xint = (-b)/m;
        System.out.println("Intercept");
        System.out.println(yint);
        System.out.println(xint);
        //quadratics
        double a = 1;
        double b1 = -1;
        double c = -6;
        double ans1 = (-b1 +(Math.sqrt(b1*b1 -(4*a*c))))/2*a;
        double ans2 = (-b1 -(Math.sqrt(b1*b1 -(4*a*c))))/2*a;
        System.out.println("Quadatics");
        System.out.println(ans1);
        System.out.println(ans2);

    }
}
