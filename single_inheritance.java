class Animal2{
	void eat() {
		System.out.println("Animal is eating");
	}
}
class dog2 extends Animal2{
	void bark() {
		System.out.println("Dog is barking");
	}
}
public class single_inheritance {
	public static void main(String[] args) {
		dog2 d=new dog2();
		d.eat();
		d.bark();
	}
}
