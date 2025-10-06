package BasicjavaPackage;

import java.time.chrono.IsoChronology;
import java.util.Scanner;

public class loop {

	public void whiletest()

	{
		System.out.println("enter the number e.g. 1, 2,3...");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int originalnum = n;
		int d;
		int rev = 0;

		while (n > 0)

		{
			d = n % 10;
			rev = rev * 10 + d;
			n = n / 10;
		}
		System.out.println("enter the vaue of number" + rev);
		if (rev == originalnum)

		{
			System.out.println("number is Palindrom");
		}

		else {

			{
				System.out.println("number is not palndrom");
			}
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		loop w = new loop();
		w.whiletest();
	}

}
