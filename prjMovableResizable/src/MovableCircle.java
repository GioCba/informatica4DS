public class MovableCircle extends Circle implements Moveable {

    public MovableCircle(float raggio, MovablePoint center) {
        super(raggio, center);
        this.centro = new MovablePoint(center);
    }

    public MovableCircle(MovableCircle other) {
        super(other.raggio, other.centro);
        this.centro = new MovablePoint((MovablePoint) other.centro);
    }

    @Override
    public void moveUp(float d) {
        if (centro instanceof MovablePoint p) {
            p.moveUp(d);
        }
    }

    @Override
    public void moveDown(float d) {
        if (centro instanceof MovablePoint p) {
            p.moveDown(d);
        }
    }

    @Override
    public void moveLeft(float d) {
        if (centro instanceof MovablePoint p) {
            p.moveLeft(d);
        }
    }

    @Override
    public void moveRight(float d) {
        if (centro instanceof MovablePoint p) {
            p.moveRight(d);
        }
    }
}
