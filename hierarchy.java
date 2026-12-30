
class Animal3{
	void eats() {
		System.out.println("animal eats");
	}
}
class Dog3 extends Animal3{
	void barks() {
		System.out.println("dog barks");
	}
}
class Puppy3 extends Animal3{
	void weeps() {
		System.out.println("puppy weeps");
	}
}
public class hierarchy {
	public static void main(String[] args) {
		Dog3 d=new Dog3();
		Puppy3 p=new Puppy3();
		d.eats();
		d.barks();
		p.eats();
		p.weeps();

	}

}