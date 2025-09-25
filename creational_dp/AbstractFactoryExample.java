abstract class AbstractFactory {
    abstract Shape getShape(String shapeType);
}

class WindowsFactory extends AbstractFactory {
    @Override
    Shape getShape(String shapeType) {
        if (shapeType == null) {
            return null;
        }
        if (shapeType.equalsIgnoreCase("CIRCLE")) {
            return new Circle();
        } else if (shapeType.equalsIgnoreCase("RECTANGLE")) {
            return new Rectangle();
        }
        return null;
    }
}

class MacFactory extends AbstractFactory {
    @Override
    Shape getShape(String shapeType) {
        if (shapeType == null) {
            return null;
        }
        if (shapeType.equalsIgnoreCase("CIRCLE")) {
            return new Circle();
        } else if (shapeType.equalsIgnoreCase("RECTANGLE")) {
            return new Rectangle();
        }
        return null;
    }
}

abstract class Shape {
    abstract void draw();
}

class Circle extends Shape {
    @Override
    void draw() {
        System.out.println("Inside Circle::draw() method.");
    }
}

class Rectangle extends Shape {
    @Override
    void draw() {
        System.out.println("Inside Rectangle::draw() method.");
    }
}

class FactoryProducer {
    public static AbstractFactory getFactory(String choice) {
        if (choice.equalsIgnoreCase("WINDOWS")) {
            return new WindowsFactory();
        } else if (choice.equalsIgnoreCase("MAC")) {
            return new MacFactory();
        }
        return null;
    }
}


// maybe some classic example with view, buttonview, textview, checkboxview factories
public class AbstractFactoryExample {
    public static void main(String[] args) {
        // Implementation of Abstract Factory Pattern can be added here.
        AbstractFactory windowsFactory = FactoryProducer.getFactory("WINDOWS");
        AbstractFactory macFactory = FactoryProducer.getFactory("MAC");
        Shape circle = windowsFactory.getShape("CIRCLE");
        circle.draw();  
        Shape rectangle = macFactory.getShape("RECTANGLE");
        rectangle.draw();
    }
}