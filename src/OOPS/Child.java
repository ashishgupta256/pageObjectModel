package OOPS;

import javax.swing.event.TreeWillExpandListener;

public class Child extends parents {

	public void homework()

	{
		System.out.println("Child work do homework");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Child c = new Child();
		c.homework();
		c.paybill();
		c.farmhouse();

		parents p = new Child();
		p.paybill();
		p.farmhouse();

		Child c1 = (Child) new parents();
		c1.homework();
		c1.paybill();
		c1.farmhous