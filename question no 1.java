class Print1To10 {
    void printNumbers() {
        int i = 1;
        while (i <= 10) {
            System.out.print(i + " ");
            i++;
        }
    }

    public static void main(String[] args) {
        Print1To10 obj = new Print1To10();
        obj.printNumbers();
    }
}