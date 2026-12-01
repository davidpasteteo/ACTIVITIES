class ShapeDemo {
    public static void main(String[] args) {
        try {
            Shape[] shapes = {new Rectangle(5, 4), new Circle(3)};

            for (Shape shape : shapes) {
                System.out.println(shape.toString() + ": " + String.format("%.2f", shape.calculateArea()));
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

abstract class Shape {
    private String name;

    public Shape(String name) {
        setName(name);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.name = name.trim();
    }

    public abstract double calculateArea();
}

class Rectangle extends Shape {
    private int length;
    private int width;

    public Rectangle(int length, int width) {
        super("Rectangle");
        setLength(length);
        setWidth(width);
    }

    public int getLength() {
        return length;
    }

    public int getWidth() {
        return width;
    }

    public void setLength(int length) {
        if (length <= 0) {
            throw new IllegalArgumentException("Length must be greater than 0.");
        }
        this.length = length;
    }

    public void setWidth(int width) {
        if (width <= 0) {
            throw new IllegalArgumentException("Width must be greater than 0.");
        }
        this.width = width;
    }

    @Override
    public double calculateArea() {
        return (double) length * width;
    }

    @Override
    public String toString() {
        return getName() + " (" + length + " \u00D7 " + width + ")";
    }
}

class Circle extends Shape {
    private int radius;

    public Circle(int radius) {
        super("Circle");
        setRadius(radius);
    }

    public int getRadius() {
        return radius;
    }

    public void setRadius(int radius) {
        if (radius <= 0) {
            throw new IllegalArgumentException("Radius must be greater than 0.");
        }
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public String toString() {
        return getName() + " (radius " + radius + ")";
    }
}
