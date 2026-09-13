public class Function_practice {
    public static void main(String[] args){
        int x = 129834; 
        test(x);
        long[] Array = {20,7,9,2,1,3,4,5,6,2,4,9,12};
        long[] Array1 = factorial(Array);
        for(int i = 0; i < Array1.length;i++){
            System.out.println(Array1[i]);
        }

    }
    static void test(int a){
        if(a%2 == 0){
            System.out.println("True");
        }else{
            System.out.println("False");
        }
    }
    static long[] factorial(long[] nums){
        for(int i = 0; i < nums.length;i++){
            for(long j = nums[i]-1; j > 0;j--){
                nums[i] *= j;
            }
            
        }
        return nums;
    }
}
