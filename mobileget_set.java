package oops;
class mobile{
	private String brand;
	private String model;
	private double price;
	
	public void setmobile(double price,String model,String brand) {
		this.price=price;
		this.model=model;
		this.brand=brand;
		
	}
	
	public String getbrand() {
		return brand;
	}
	public String getmodel() {
		return model;
	}
	public double getprice() {
		return price;
	}
}
public class mobileget_set {

	public static void main(String[] args) {
		mobile s=new mobile();
		s.setmobile(7, "s25 ultra", "sam");
		System.out.println("brand "+s.getbrand());
		System.out.println("model "+s.getmodel());
		System.out.println("price "+s.getprice());
		
	}

}
