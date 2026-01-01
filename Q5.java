public class Q5 {
    public static void printNumbers() {
        int i = 1;
        int sum = 0;
        while (i <= 10) {
            sum += i;
            i++;
        }
        System.out.print(sum + " ");
    }
    public static void main(String[] args) {
        printNumbers();
    }
}
