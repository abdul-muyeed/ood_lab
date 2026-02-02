import java.util.ArrayList;
import java.util.List;

public class Filterpattern {

    public static void main(String[] args) {
      List<Person> persons = new ArrayList<>();
      persons.add(new Person("Robert","M"));
      persons.add(new Person("John", "M"));
      persons.add(new Person("Laura", "Female"));
      persons.add(new Person("Diana", "Female"));
      persons.add(new Person("Mike", "M"));
      persons.add(new Person("Bobby", "M"));
      Filter male = new Male();
      System.out.println("Single");
      printPersons(male.meetFilter(persons));

    }
    public static void printPersons(List<Person> persons){
   
      for (Person person : persons) {
         System.out.println("Person : [ Name : " + person.getName() + ", Gender : " + person.getGender() + " ]");
      }
   }      
    
}

class Person {
    private String name;
    private String gender;
    public Person(String name, String gender) {
        this.name = name;
        this.gender = gender;
    }
    public String getName() {
        return name;
    }
    public String getGender() {
        return gender;
    }
}

interface Filter {
    public List<Person> meetFilter(List<Person> persons);
}
class Male implements Filter {
    public List<Person> meetFilter(List<Person> persons){
        List<Person> malePersons = new ArrayList<>();
        for(Person person:persons){
            if(person.getGender().equalsIgnoreCase("M")){
                malePersons.add(person);
            }
        }
        return malePersons;
    } 
}
class Female implements Filter {
    public List<Person> meetFilter(List<Person> persons){
        List<Person> femalePersons = new ArrayList<>();
        for(Person person:persons){
            if(person.getGender().equalsIgnoreCase("F")){
                femalePersons.add(person);
            }
        }
        return femalePersons;
    } 
}
class AndFilter implements Filter {
    private Filter firstFilter, secondFilter;
    
    public AndFilter(Filter firstFilter, Filter secondFilter) {
        this.firstFilter = firstFilter;
        this.secondFilter = secondFilter;
    }
    public List<Person> meetFilter(List<Person> persons){
        List<Person> firstFilterPersons = firstFilter.meetFilter(persons);
        return secondFilter.meetFilter(firstFilterPersons);
    }
    
}

class OrFilter implements Filter {
    private Filter firstFilter, secondFilter;
    
    public OrFilter(Filter firstFilter, Filter secondFilter) {
        this.firstFilter = firstFilter;
        this.secondFilter = secondFilter;
    }
    public List<Person> meetFilter(List<Person> persons){
        List<Person> firstFilterPersons = firstFilter.meetFilter(persons);
        List<Person> secondFilterPersons = secondFilter.meetFilter(persons);
        for(Person person: secondFilterPersons){
            if(!firstFilterPersons.contains(person)){
                firstFilterPersons.add(person);
            }
        }
        return firstFilterPersons;
    }
    
}