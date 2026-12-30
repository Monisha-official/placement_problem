class dad{
	int money=2000;
	void showMoney() {
		System.out.println("dad has Rs:"+money);
	}
}
class son extends dad{
	void useMoney() {
		System.out.println("son is using the money");
	}
}
public class single_inheritance1 {

	public static void main(String[] args) {
		son s=new son();
		s.showMoney();
		s.useMoney();

	}

}
