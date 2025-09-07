class Rectangle {
    int length;
    int width;

    void setData(int a, int b) {
        length = a;
        width = b;
    }

    void dispData() {
        System.out.println("Length is " + length);
        System.out.println("Width is " + width);
    }
}

class RectangleMain {
    public static void main(String[] args) {
        Rectangle ob = new Rectangle();
        ob.setData(10, 20);
        ob.dispData();

        Rectangle ob1 = new Rectangle();
        ob1.setData(100, 200);
        ob1.dispData();

        System.out.println("Program ends...");
    }
}
