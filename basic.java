package polymorphism;
class animal{
	void sound() {
		System.out.println("Animal make sound");
	}
}
class dog  extends animal{
	void sound() {
		System.out.println("dog barks");
	}
}
class cat extends animal{
	void sound(){
		System.out.println("cat meow");
	}
}
public class basic {

	public static void main(String[] args) {
		animal a;
		a=new dog();
		a.sound();
		a=new cat();
		a.sound();
	}

}
