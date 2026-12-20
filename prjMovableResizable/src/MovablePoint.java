public class MovablePoint extends Point implements Moveable {
    public MovablePoint(float x, float y) {
        super(x, y);
    }

    public MovablePoint(MovablePoint other) {
        super(other.x, other.y);
    }

    @Override
    public void moveUp(float d) {
        y += d;
    }

    @Override
    public void moveDown(float d) {
        y -= d;
    }

    @Override
    public void moveLeft(float d) {
        x -= d;
    }

    @Override
    public void moveRight(float d) {
        x += d;
    }
}
