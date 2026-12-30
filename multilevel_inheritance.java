class A{
	int one=1;
}
class B extends A{
	int two=2;
}
class c extends B{
	int three=3;
}
public class multilevel_inheritance {

	public static void main(String[] args) {
		c ob=new c();
		System.out.println(ob.three);
		System.out.println(ob.two);
		System.out.println(ob.one);
	}

}
