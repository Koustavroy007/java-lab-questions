public class Q29 {
     public static void palindrome(){
        int num = 121 , rev =0 , orgnum = num;
        
        while (num>0) {
            rev = rev*10 +( num%10);
            num = num/10;
        }
        System.out.println(orgnum == rev ? "Palindrome" : "Not palindrome");
    }
    public static void main(String[] args) {
        palindrome();
    }
}
