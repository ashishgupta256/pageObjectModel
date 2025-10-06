package BasicjavaPackage;

import java.nio.file.attribute.UserDefinedFileAttributeView;
import java.security.PublicKey;

public class Drivinglinaceelibigi {

	public void maincheckDL() {

		int age = 15;

		if (age > 18 && age <60)

		{
			System.out.println("user is elibiable for DL");

		}

		else if (age > 60)

		{
			System.out.println(("user is not elibiale for DL"));
		}

		else {
			System.out.println("use is not eligiable to DL");
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

// if the user age is 34 then check is is eligible to driving license

		Drivinglinaceelibigi d = new Drivinglinaceelibigi();
		d.maincheckDL();

	}

}
