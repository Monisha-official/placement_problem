package string;

import java.util.Scanner;

public class remove_bracket_toalgebra_equation {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String expr=sc.nextLine();
		String result=expr.replaceAll("[(){}\\[\\]]", "");
		System.out.println(result);
	}

}
