public class Q4 {
    public static void printNumbers() {
        int i = 1;
        while (i <= 20) {
            if (i % 2 != 0) {
                System.out.print(i + " ");
            }
            i++;
        }
    }

    public static void main(String[] args) {
        printNumbers();
    }
}
