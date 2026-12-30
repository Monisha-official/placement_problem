package oops;

class Cars {

    String colour = "Blue";
    int speed = 0;

    void accelerate() {//behavior method name
        speed = speed + 20;//variable is 
    }

    void brake() {
        speed = 0;
    }

    void display() {
        System.out.println("Colour: " + colour);
        System.out.println("Speed: " + speed);
    }
}

public class car {

    public static void main(String[] args) {

        Cars c1 = new Cars();

        c1.display();

        c1.accelerate();

        c1.display();

        c1.brake();

        c1.display();
    }
}