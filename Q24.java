public class Q24 {
    public static void largest(){
        int[] arr = {5,8,2,9};
        int max =arr[0];
        for(int x:arr){
            if(max<x){
                max=x;
            }
        }
        System.out.println(max);
    }
    public static void main(String[] args) {
        largest();
    }
}
