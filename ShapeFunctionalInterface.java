interface Shape {
    void draw();
}

public class ShapeFunctionalInterface {
    public static void main(String[] args) {

        Shape circle = () -> System.out.println("circle darwing");
        Shape rectangle = () -> System.out.println("rectangle drawing");
        circle.draw();
        rectangle.draw();
    }
    
}
