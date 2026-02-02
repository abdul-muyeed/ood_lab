import java.util.ArrayList;
import java.util.List;

public class BuilderPattern {
    public static void main(String[] args) {
        MealBuilder mealBuilder = new MealBuilder();
        Meal vegMeal = mealBuilder.prepareVegMeal();
        System.out.println("Veg Meal");
        vegMeal.showItems();
        System.out.println("Total Cost: " + vegMeal.getCost());

        Meal nonVegMeal = mealBuilder.prepareNonMeal();
        System.out.println("\nNon-Veg Meal");
        nonVegMeal.showItems();
        System.out.println("Total Cost: " + nonVegMeal.getCost());
        
    }
}
interface Packing {
    String pack();
}
interface Item {
    String name();
    Packing packing();
    float price();
}

class Wrapper implements Packing {
    public String pack(){
        return "wrapper";
    }
}
class Bottle implements Packing {
    public String pack(){
        return "bottle";
    }
}
abstract class Burger implements Item {
    public Packing packing(){
        return new Wrapper();
    }
}
abstract class ColdDrink implements Item {
    public Packing packing(){
        return new Bottle();
    }
}

class VegBurger extends Burger {
    public float price(){
        return 99.99f;
    }
    public String name(){
        return "Veg Burger";
    }
}
class ChickenBurger extends Burger {
    public float price(){
        return 129.99f;
    }
    public String name(){
        return "Chicken Burger";
    }
}

class Coke extends ColdDrink {
    public float price(){
        return 19.99f;
    }
    public String name(){
        return "Coke";
    }
}

class Pepsi extends ColdDrink {
    public float price(){
        return 29.99f;
    }
    public String name(){
        return "Pepsi";
    }
}

class Meal {
    private List<Item> items = new ArrayList<>();
    public void addItem(Item item){
        items.add(item);
    }
    public String getCost(){
        float cost = 0.0f;
        for(Item item:items){
            cost += item.price();
        }
        return String.format("%.2f", cost);
    }
    public void showItems(){
   
      for (Item item : items) {
         System.out.print("Item : " + item.name());
         System.out.print(", Packing : " + item.packing().pack());
         System.out.println(", Price : " + item.price());
      }		
   }	
}
class MealBuilder {
    public Meal prepareVegMeal(){
        Meal meal = new Meal();
        meal.addItem(new VegBurger());
        meal.addItem(new Coke());
        return meal;
    }
    public Meal prepareNonMeal(){
        Meal meal = new Meal();
        meal.addItem(new ChickenBurger());
        meal.addItem(new Coke());
        return meal;
    }
}