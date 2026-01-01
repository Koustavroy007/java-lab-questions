class Print10To1 {
    void printNumbers() {
        int i = 10;
        while (i >= 1) {
            System.out.print(i + " ");
            i--;
        }
    }

    public static void main(String[] args) {
        Print10To1 obj = new Print10To1();
        obj.printNumbers();
    }
}
