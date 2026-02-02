public class SingletonPattern {
    public static void main(String[] args) {
        Singleton singleton = Singleton.getInstance();
        singleton.show();
    }
}

class Singleton {
    private static Singleton instance;
    private Singleton() {}
    static Singleton getInstance(){
        if(instance == null){
            instance = new Singleton();
        }
        return instance;
    }
    void show(){
        System.out.println("hello world");
    }
}
