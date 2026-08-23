public class Difficult_practice {
    public static void main(String[] args){
        int[] array = {18, 19, 26, 16, 20, 23, 13, 30, 15, 28};
        int blackjack =0;
        for(int i = 0; i < array.length;i++){
            if((array[i]<= 21)&& array[i]>blackjack){
                blackjack = array[i];
            }
        }
        System.out.println("blackjack");
        System.out.println(blackjack);
        
    }
}
