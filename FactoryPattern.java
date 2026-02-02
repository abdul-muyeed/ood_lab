public class FactoryPattern {
    public static void main(String[] args) {
        ShapeFactory shapeFactory = new ShapeFactory();
        Shape shape = shapeFactory.getShape("R");
        shape.draw();
    }
}

class ShapeFactory {
    public Shape getShape(String shapeType){
        if(shapeType.equalsIgnoreCase("R")){
            return new Rectangle();
        }else if(shapeType.equalsIgnoreCase("S")){
            return new Square();
        }
        return null;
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
