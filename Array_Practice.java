import java.util.ArrayList;
import java.util.List;

public class Array_Practice {
    public static void main(String[] args){
        int[] array = {3000,-100,1};
        int max = 0;
        for(int i =0; i < array.length;i++){
            if(array[i] > max){
                max = array[i];
            }
        }
        System.out.println("Max");
        System.out.println(max);
        double sum = 0;
        List<Double> list = new ArrayList<>();
        list.add(1.1);
        list.add(1.2);
        list.add(1.3);
        list.add(1.4);
        list.add(1.5);
        for(double element : list){
            sum += element;
        }
        sum /= 5;
        System.out.println("Average");
        System.out.println(sum);
    }
}
