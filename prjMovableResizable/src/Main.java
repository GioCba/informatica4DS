public class Main {
    public static void main(String[] args) {
        MovableCircle c = new MovableCircle(5, new MovablePoint(5, 5));

        System.out.println("-- MovableCircle --");

        System.out.println(c.toString());

        c.resize(0.10f);
        c.moveDown(5.0f);

        System.out.println(c.toString());

        System.out.println();
        System.out.println();

        System.out.println("-- MovableCilinder --");

        MovableCilinder cil = new MovableCilinder(15, new MovableCircle(10, new MovablePoint(5, 5)));

        System.out.println(cil.toString());

        cil.resize(0.10f);
        cil.moveUp(5.0f);

        System.out.println(cil.toString());
    }
}