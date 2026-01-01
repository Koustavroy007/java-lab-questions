public class Q10 {
    //do while loop even numbers upto 10
    public static void printNumbers(){
        int i =1;
        do{
            if (i%2==0) {
                System.out.println(i);
            }
            i++;
        }while(i<=10);
    }
    public static void main(String[] args) {
        printNumbers();
    }
}
