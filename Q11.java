public class Q11 {
    public static void printNumbers(){
        int num =123 , sum =0;
        do {
            sum+=num%10;;
            num/=10;
        } while (num>0);
        System.out.println(sum);
    }
    public static void main(String[] args) {
        printNumbers();
    }
}
