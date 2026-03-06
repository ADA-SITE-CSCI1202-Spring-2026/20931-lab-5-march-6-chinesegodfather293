public class Point implements Movable{
    int x;
    int y;
    public Point(int x, int y){
        this.x = x;
        this.y = y;
    }
    @Override
    public void moveDown() {
        this.y--;
    }
    @Override
    public void moveLeft() {
        this.x--;
    }
    @Override
    public void moveRight() {
        this.x++;
    }
    @Override
    public void moveUp() {
        this.y++;
    }
    public String toString() {
        return "(" + x + "," + y + ")";
    }
}
