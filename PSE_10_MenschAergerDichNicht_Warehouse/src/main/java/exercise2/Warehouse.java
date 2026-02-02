package de.unistuttgart.iste.sqa.pse.sheet10.homework.exercise2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;

/**
 * Represents a warehouse that can hold a fixed number of items.
 * 
 * @author Lisa Herrmann, Mark Reissenberger, Daniel Sperber
 * @version 21.01.2022
 * 
 * 	And now: Ein Witz für Bonuspunkte :)
 * „Ich werde immer gefragt, ob ich was gegen Badener hätte“, sagt der Württemberger.
 * „Aber ich muss mal deutlich erklären: Das stimmt nicht. Ich habe nix gegen Badener – 
 *  zumindest nichts, was hilft!“ 
 * 
 */
public final class Warehouse {
    //@ private instance invariant capacity > 0;
    //@ private instance invariant numberOfItems >= 0;
    //@ private instance invariant numberOfItems <= capacity;

    private final int capacity;
    private int numberOfItems;
  
    
    private final List<Optional<Item>> itemList = new ArrayList<Optional<Item>>(); 
    private final HashMap<ItemIdentification, Integer> positionMap = new HashMap<ItemIdentification, Integer>(); 
    
	/*@
	  @ requires capacity > 0;
	  @ ensures this.capacity == capacity;
	  @*/
    
    /**
     * Creates a new warehouse with the given capacity.
     *
     * @param capacity Capacity of the warehouse in items.
     * @throws IllegalArgumentException If the preconditions are not satisfied.
     */
    public Warehouse(final int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("A warehouse must have a minimum capacity of 1.");
        }
        this.capacity = capacity;
        numberOfItems = 0;
        for (int i = 0; i<capacity; i++) {
        	itemList.add(Optional.empty()); 
        }   
    }
    
    
   
    /**
    * Adds an item to the warehouse where there is free space
    * @param item item to add
    */
    public void addItem(final Item item) {
    	if (numberOfItems == capacity) {
    		throw new IllegalStateException();
    	}
    	for (int i = 0; i<capacity; i++) {
    		if (itemList.get(i).isEmpty()) {
	    		itemList.set(i, Optional.of(item)); 
	    		positionMap.put(item.getIdentification(), i);
	    		break;
    		}
    	}
        numberOfItems++;
    }
    
    /**
    * @throws IndexOutOfBoundsException if compartmentNumber >= warehouse.capacity
    * @throws NullPointerException when trying to remove a nonexistant item
    * @ensures one item in the given position
    */
    public void removeItem(final int compartmentNumber) throws IndexOutOfBoundsException, NullPointerException {
    	 Item item = itemList.get(compartmentNumber).get(); // get's Optional<Item>  -> item
    	 ItemIdentification identification = item.getIdentification();
    	 itemList.set(compartmentNumber, Optional.empty());
    	 positionMap.remove(identification);
    	 
        numberOfItems--;
    }
    
    /**
    * Gets the item on the given index position as Optional.
    * Can be empty
    * @parameter int compartmentNumber: The position of the item that should be returned
    * @throw IndexOutOfBoundsException if index >= warhouse.capacity is used
    * @return Optional<Item> item, 
    */ 
    public Optional<Item> getItem(final int compartmentNumber) throws IndexOutOfBoundsException {
        return itemList.get(compartmentNumber);       
    }
    
    /**
    * Returns the index position where the given item type can be found
    * can be empty optional.
    * @return Optional<Integer> array index of the given item identification
    */ 
    public Optional<Integer> getCompartmentNumberOf(final ItemIdentification identification) {
        if (identification == null){
        	throw new IllegalArgumentException();
        }
		return Optional.ofNullable(positionMap.getOrDefault(identification, null));
    }
	
	/*@
	  @ ensures \result == capacity;
	  @*/

    /**
     * @return The capacity of this warehouse in items.
     */
    public /*@ pure @*/ int getCapacity() {
        return capacity;
    }
	
	/*@
	  @ ensures \result == numberOfItems;
	  @*/

    /**
     * @return The number of items in this warehouse.
     */
    public /*@ pure @*/ int getNumberOfItems() {
        return numberOfItems;
    }

}
