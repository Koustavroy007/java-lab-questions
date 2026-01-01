public class Q18 {
    public static void factorial(){
        int fact = 1;
        for (int i = 1; i <= 5; i++) {
             fact *= i;
        }
        System.out.println(fact);
    }
    public static void main(String[] args) {
        factorial();
    }
}
