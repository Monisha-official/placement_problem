
class person{
	String name;
	int age;
	person(String name,int age){
		this.name=name;
		this.age=age;//constructor oda parameter
		System.out.println("Person constructor called");
	}
}
class employee extends person{//extends inherits only variable and method not constructor
	int employeeid;
	double salary;
	employee(String name,int age,int employeeid,double salary){
		super(name,age);//super=to call parent class constructor 
		this.employeeid=employeeid;
		this.salary=salary;
		System.out.println("employee constructor called");
	}
	
}
class manager extends employee{
	String department;
	manager(String name,int age,int employeeid,double salary,String department){
		super(name,age,employeeid,salary);//to call the constructor ts parent was employee
		this.department=department;
		System.out.println("manager called");
	}
	void display() {
		System.out.println("NAme:" + name);
		System.out.println("Age:" + age);
		System.out.println("Employee id:" + employeeid);
		System.out.println("Salary:" + salary);
		System.out.println("Department:" + department);
		
	}
	
	
}
public class realtime {
	public static void main(String[] args) {
		manager m= new manager("Mowna",20,101,200000,"IT");
		m.display();
	}

}