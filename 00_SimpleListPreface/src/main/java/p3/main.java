package de.unistuttgart.dsass2022.ex00.p3;

import java.util.Iterator;

/*
 * Simple testing
 */
class main {

	public static void main(String[] args) {
		SimpleList list = new SimpleList();
		

		Iterator iter = list.iterator();
		while (iter.hasNext()) {
			System.out.println(iter.next());
		}
		System.out.println("Done Empty Iterator");
		
		iter = list.skippingIterator(2);
		while (iter.hasNext()) {
			System.out.println(iter.next());
		}
		System.out.println("Done Empty Skipping Iterator");
		
		list.append("a");
		list.append("b");
		list.append("c");
		list.append("d");
		list.append("e");
		list.append("f");
		list.append("g");
		list.append("h");

		iter = list.iterator();
		while (iter.hasNext()) {
			System.out.println(iter.next());
		}
		
		System.out.println("Now Skipping b, c e, f, h");
		
		iter = list.skippingIterator(2);
		while (iter.hasNext()) {
			System.out.println(iter.next());
		}
		System.out.println("Iterator has next?: " + iter.hasNext());
		
		//System.out.println("Testing negative skipp.");
		
		//iter = list.skippingIterator(-1);
		//while (iter.hasNext()) {
		//	System.out.println(iter.next());
		//}

	}
	
}
