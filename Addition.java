class Addition {
    int a = 20;
    int b = 50;

    void sum(int x, int y) {
        int sum = a + b;
        System.out.println("addition=" + sum);
    }

    public static void main(String args[]) {
        Addition obj = new Addition();
        obj.sum(10, 20); // Passes arguments to x and y
    }
}