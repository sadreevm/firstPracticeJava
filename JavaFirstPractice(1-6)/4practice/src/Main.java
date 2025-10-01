abstract class Shape {
    public abstract String getType();
    public abstract double getArea();
    public abstract double getPerimeter();
    @Override
    public String toString(){
        return "Фигура " + getType() + " Площадь "
                + getArea() + " Периметр " + getPerimeter();
    }
}

class Circle extends Shape {
    private double radius;

    public Circle(double radius){
        this.radius = radius;
    }

    @Override
    public String getType(){
        return "Окружность";
    }

    @Override
    public double getArea(){
        return Math.PI * Math.pow(radius,2);
    }

    @Override
    public double getPerimeter(){
        return 2*Math.PI*radius;
    }
}


class Rectangle extends Shape {
    private double length;
    private double width;

    public Rectangle(double length, double width){
        this.length = length;
        this.width = width;
    }

    @Override
    public String getType(){
        return "Прямоугольник";
    }

    @Override
    public double getArea(){
        return length*width;
    }

    @Override
    public double getPerimeter(){
        return 2*(length+width);
    }
}

class Square extends Rectangle{

    public Square(double side){
        super(side, side);
    }

    @Override
    public String getType(){
        return "Квадрат";
    }
}


class ShapeTest{
    public static void main(String[] args) {
        Shape circle = new Circle(5);
        Shape rectangle = new Rectangle(3,4);
        Shape square = new Square(4);

        System.out.println(circle);
        System.out.println("----------------------------------");
        System.out.println(rectangle);
        System.out.println("----------------------------------");
        System.out.println(square);
    }
}
