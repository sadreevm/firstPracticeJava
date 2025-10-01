interface Movable {
    void moveUp();

    void moveDown();

    void moveLeft();

    void moveRight();
}

class MovablePoint implements Movable {
    int x, y;
    int xSpeed, ySpeed;

    public MovablePoint(int x, int y, int xSpeed, int ySpeed) {
        this.x = x;
        this.y = y;
        this.xSpeed = xSpeed;
        this.ySpeed = ySpeed;
    }

    @Override
    public void moveUp() {
        y -= ySpeed;
    }

    @Override
    public void moveDown() {
        y += ySpeed;
    }

    @Override
    public void moveLeft() {
        x -= xSpeed;
    }

    @Override
    public void moveRight() {
        x += xSpeed;
    }

    @Override
    public String toString() {
        return "MovablePoint(" + "x=" + x + ", y=" + y + ')';
    }
}

class MovableCircle implements Movable {
    private int radius;
    private MovablePoint center;

    public MovableCircle(int x, int y, int xSpeed, int ySpeed, int radius) {
        center = new MovablePoint(x, y, xSpeed, ySpeed);
        this.radius = radius;
    }

    @Override
    public void moveUp() {
        center.moveUp();
    }

    @Override
    public void moveDown() {
        center.moveDown();
    }

    @Override
    public void moveRight() {
        center.moveRight();
    }

    @Override
    public void moveLeft() {
        center.moveLeft();
    }

    @Override
    public String toString() {
        return "MovableCircle(center=" + center + ", radius=" + radius + ')';
    }
}

class MovableRectangle implements Movable {
    private MovablePoint topLeft;
    private MovablePoint bottomRight;

    public MovableRectangle(int x1, int y1, int x2, int y2, int xSpeed, int ySpeed) {
        // Создаем две точки с одинаковой скоростью
        topLeft = new MovablePoint(x1, y1, xSpeed, ySpeed);
        bottomRight = new MovablePoint(x2, y2, xSpeed, ySpeed);
    }

    @Override
    public void moveUp() {
        topLeft.moveUp();
        bottomRight.moveUp();
    }

    @Override
    public void moveDown(){
        topLeft.moveDown();
        bottomRight.moveDown();
    }

    @Override
    public void moveLeft(){
        topLeft.moveLeft();
        bottomRight.moveLeft();
    }

    @Override
    public void moveRight(){
        topLeft.moveRight();
        bottomRight.moveLeft();
    }

    @Override
    public String toString() {
        return "MovableRectangle(topLeft=" + topLeft + ", bottomRight=" + bottomRight + ')';
    }
}


    public class Main {
        public static void main(String[] args) {
            MovablePoint point = new MovablePoint(10, 20, 5, 5);
            System.out.println("Исходное положение точки: " + point);
            point.moveUp();
            System.out.println("Точка после движения вверх: " + point);
            point.moveRight();
            System.out.println("Точка после движения вправо: " + point);
            System.out.println("-------------------------------------------");

            MovableCircle circle = new MovableCircle(15, 25, 3, 3, 10);
            System.out.println("Исходное положение круга: " + circle);
            circle.moveDown();
            System.out.println("Круг после движения вниз: " + circle);
            circle.moveLeft();
            System.out.println("Круг после движения влево: " + circle);
            System.out.println("---------------------------------------------");


            MovableRectangle rect = new MovableRectangle(10, 20,30,10, 5,5);
            System.out.println("Исходное положение прямоугольника: " + rect);
            rect.moveDown();
            System.out.println("Прямоугольник после движения вниз: " + rect);
            rect.moveLeft();
            System.out.println("Прямоугольник после движения налево: " + rect);
        }
    }
