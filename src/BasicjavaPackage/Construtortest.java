package BasicjavaPackage;

import java.time.chrono.IsoChronology;

public class Construtortest {

	static String Firstname;
	static int age;

	public Construtortest() {
		Firstname = "Ashish";

	}

	public Construtortest(int i) 
	{

		age = i;

	}

	public String construtormethod()
			
			{
				String middlename = "kumar";
				return middlename;
			}

	public static void main(String[] args) {

		String surname = "Gupta";
		Construtortest c = new Construtortest();
		String middlename = c.construtormethod();
		System.out.println("my name is..> " + Firstname + " "+ middlename +" "+ surname);
		Construtortest c1= new Construtortest(56);
				System.out.println("my age is"+ " " +age );

		// TODO Auto-generated method stub

	}

}
