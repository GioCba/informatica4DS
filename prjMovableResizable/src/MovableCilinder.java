public class MovableCilinder extends Cilinder implements Moveable {

    public MovableCilinder(float altezza, MovableCircle base) {
        super(altezza, base);
        this.base = new MovableCircle(base);
    }

    @Override
    public void moveUp(float d) {
        if (base instanceof MovableCircle b) {
            b.moveUp(d);
        }
    }

    @Override
    public void moveDown(float d) {
        if (base instanceof MovableCircle b) {
            b.moveDown(d);
        }
    }

    @Override
    public void moveLeft(float d) {
        if (base instanceof MovableCircle b) {
            b.moveLeft(d);
        }
    }

    @Override
    public void moveRight(float d) {
        if (base instanceof MovableCircle b) {
            b.moveRight(d);
        }
    }
}
