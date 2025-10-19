class Animal {
    final void sleep() {
        System.out.println("Sleeping...");
    }
}

class Dog extends Animal {
    // void sleep() { } ❌ This would cause a compile-time error
}
public class finali {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.sleep();
    }
}
