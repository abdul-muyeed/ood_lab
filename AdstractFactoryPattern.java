public class AdstractFactoryPattern {
    public static void main(String[] args) {
        AbstractFactory shapeFactory = FactoryProducer.getFactory(false);
        Shape shape = shapeFactory.getShape("S");
        shape.draw();
    }
}


interface Shape {
    void draw();    
}

class Rectangle implements Shape {
    public void draw(){
        System.out.println("drawing Rectangle");
    }
}
class Square implements Shape {
    public void draw(){
        System.out.println("drawing Square");
    }
}
class RoundedRectangle implements Shape {
    public void draw(){
        System.out.println("drawing Rounded Rectangle");
    }
}

class RoundedSquare implements Shape {
    public void draw(){
        System.out.println("drawing Rounded Square");
    }
}

interface AbstractFactory {
    Shape getShape(String ShapeType);
}

class RoundedShapeFactory implements AbstractFactory {
    public Shape getShape(String shapeType){
        if(shapeType.equalsIgnoreCase("R")){
            return new RoundedRectangle();
        }else if(shapeType.equalsIgnoreCase("S")){
            return new RoundedSquare();
        }
        return null;
    }
}
class ShapeFactory implements AbstractFactory {
    public Shape getShape(String shapeType){
        if(shapeType.equalsIgnoreCase("R")){
            return new Rectangle();
        }else if(shapeType.equalsIgnoreCase("S")){
            return new Square();
        }
        return null;
    }
}

class FactoryProducer{
    public static AbstractFactory getFactory(boolean rounded){
        if(rounded){
            return new RoundedShapeFactory();
        }else{
            return new ShapeFactory();
        }
    }
}