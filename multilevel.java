class Animal1{
	void eat() {
		System.out.println("the animal eat");
	}
}
class dog1 extends Animal1{
	void bark() {
		System.out.println("dog barks");
	}
}
class puppy1 extends dog1{
	void weep() {
		System.out.println("puppy weepes");
	}
}
public class multilevel {

	public static void main(String[] args) {
		puppy1 o=new puppy1();
		o.weep();
		o.bark();
        o.weep();

	}

}
