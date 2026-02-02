package de.unistuttgart.iste.sqa.pse.sheet11.homework.shopping;

import java.util.LinkedList;
import java.util.List;

/**
 * This class is for different Shopping Carts. How exciting!
 *
 * @author Lisa Herrmann, Daniel Sperber, Mark Reissenberger
 * @version 28.01.2022
 */

public class ShoppingCart {
	
	
	private double totalPrice; 
	final public Account owner; 
	private List<Item> items; 
	 
	// constructor
	// totalPrice is 0.0 after initialization 
	public ShoppingCart(final Account owner){
		this.totalPrice = 0.0;
		this.owner = owner; 
		items = new LinkedList<Item>(); 
	}
	
	/**
	 * This method returns the total Price of a Shopping Cart
	 * 
	 * @return totalPrice
	 */
	protected double getTotalPrice() {
		
		return totalPrice; 
	}
	
	/*@
	 @ ensures totalPrice increased by item.price
	 @*/
	/**
	* Add an item to the cart.
	* 
	* @param item
	*/
	public void addItem(Item item) {
		items.add(item);	
		totalPrice += item.price;
	}
	/*@
	 @ requires size of Item to be at least as big as the index
	/**
	 * Gets the item of a Shopping Cart at a specific index 
	 * 
	 * @param index
	 * @return item
	 */
	public Item getItemAt(int index) {
		
		return items.get(index); 
	}

}
