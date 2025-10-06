package OOPS;

import java.awt.geom.Area;
import java.security.PublicKey;

import javax.naming.NameAlreadyBoundException;

public class Overloading 
{
	
	public Overloading()
	
	{
		System.out.println("my name is construor1");
	}

	public Overloading(int a)
	
	{
		System.out.println("my name is construor2");
	}
	
	public void area(double b, double h)
	
	{
		double area= 0.5* b* h;
		System.out.println("Area of triangle"+" "+area);
				
	}
	
	public void area (int r)
	

	{
		int square= r*r;
		
		System.out.println( "Sqare"+ " "+r* r);
		
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Overloading o = new Overloading();
		Overloading o1= new Overloading(5);
		
		o.area(6,4 );
		o.area(5);
		
			
		
	}

}
