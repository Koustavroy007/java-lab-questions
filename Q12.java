public class Q12 {
    public static void reverse(){
        int num = 123 , rev =0;

        do{
            rev = rev * 10 + (num%10);
            num/=10;
        }while(num>0);
        System.out.println(rev);
    }
    public static void main(String[] args) {
        reverse();
    }
}
