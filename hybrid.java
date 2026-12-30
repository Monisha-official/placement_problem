
class Animal {
    void eat() {
        System.out.println("animal eats");
    }
} // Close Animal class here

class Dog extends Animal {
    void barks() {
        System.out.println("dog barks");
    }
}

class Cat extends Animal {
    void meow() {
        System.out.println("cat sounds meow");
    }
}

class puppy extends Dog {
    void weeps() {
        System.out.println("puppy weeps");
    }
}

public class hybrid {
    public static void main(String[] args) {

        Dog d = new Dog();
        d.eat();
        d.barks();

        Cat c = new Cat();
        c.eat();
        c.meow();

        puppy p = new puppy();
        p.eat();
        p.barks();
        p.weeps();
    }
}
