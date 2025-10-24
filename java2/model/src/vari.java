class Test {
    static int x;
    int y;

    void display() {
        int z;
        x = 10;
        y = 20;
        z = 30;
        System.out.println("Result=" + z);
    }
}
    class Test1{
        public static void main(String[] args) {
            Test obj = new Test();
            obj.display();
        }
    }

