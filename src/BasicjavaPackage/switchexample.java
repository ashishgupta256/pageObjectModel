package BasicjavaPackage;

import java.time.Month;
import java.util.Scanner;

public class switchexample {

	public void elibilibtytest() {

		System.out.println("enter the name of Month e.g. 1, 2, ...");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		// System.out.println("");

		switch (n)

		{
		case 1:
			System.out.println("January");
			break;
		case 2:
			System.out.println("Febuary");
			break;

		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		switchexample test = new switchexample();
		test.elibilibtytest();

	}

}
