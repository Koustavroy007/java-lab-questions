public class Q7 {
    //count digit in a number
    public static void countDigits() {
        int number = 12345;
        int count = 0;
        while (number != 0) {
            number /= 10;
            count++;
        }
        System.out.println(count);
    }
    public static void main(String[] args) {
        
        countDigits();
    }
}