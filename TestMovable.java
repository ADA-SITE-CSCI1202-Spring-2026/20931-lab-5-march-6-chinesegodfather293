public class TestMovable {
    public static void main(String[] args) {

        Point p = new Point(2,3);
        p.moveUp();
        p.moveRight();
        System.out.println("Point: " + p);

        Circle c = new Circle(new Point(5,5), 3);
        c.moveLeft();
        c.moveDown();
        System.out.println(c);
    }
}