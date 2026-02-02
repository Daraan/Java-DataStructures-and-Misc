package de.unistuttgart.iste.sqa.pse.sheet11.homework.shopping;

import java.util.HashSet;
import java.util.Set;

/**
 * This class is for different Accounts in our amazing online shop
 * Each one can up to 5 fancy car...ts whyever.
 * And you add can items with private declared names.
 *
 * @author Lisa Herrmann, Mark Reissenberger, Daniel Sperber 
 * @version 28.01.2022
 * 
 *
 */
 
public class Account {
	
	//@public instance invariant numberCarts > 0 && numberCarts < 6
	public final int id;  
	protected boolean isUnderage; 
	private Set<ShoppingCart> shoppingCarts;  
	

	//constructor 
	public Account(final int id, final boolean isUnderage) {
			this.id = id;
			this.isUnderage = isUnderage; 
			shoppingCarts = new HashSet<ShoppingCart>();
			ShoppingCart firstShoppingCart = new ShoppingCart(this); 
			shoppingCarts.add(firstShoppingCart); 
	}
	
	/**
	* @throws IllegalArgumentException if not 1 <= numberCarts <= 5
	*/
	// Overloaded constructor to add 1 to 5 carts.
	public Account(final int id, final boolean isUnderage, final int numberCarts) {
		this.id = id;
		this.isUnderage = isUnderage; 
		shoppingCarts = new HashSet<ShoppingCart>();
		if (numberCarts > 5 || numberCarts < 1) {		// ensures 1..5
			throw new IllegalArgumentException(); 
		}
		for (int i = 0; i < numberCarts; i++) { 		// Add 1 to 5 carts.
			shoppingCarts.add(new ShoppingCart(this)); 
		}
	}
	
	/*@
	 @requires isInitialized;
	 @ensures the name is changed to newName 
	 @/ 
	/**
	 * Operation to change the name of the account
	 * @param newName new name of the account
	 */	
	private void changeName(String newName) {
		// this.name = "NewFancyName"
	}
	
	/*@
	@requires one ShoppingCart in shoppingCarts to has at least one item.
	@ensures all ShoppingCarts are checked out 
	@/
	/**
	* Checks out all shopping carts.
	*/
	public void checkoutCart() {
		// kaching bling bling
	}
	
}
