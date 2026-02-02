package de.unistuttgart.iste.sqa.pse.sheet10.homework.exercise2;

import java.util.HashSet;
import java.util.Optional;
import java.util.Random;
import java.util.Set;

/**
 * Represents the company from homework exercise 2.
 * 
 * @author Lisa Herrmann, Mark Reissenberger, Daniel Sperber
 * @version 21.01.2022
 * 
 */
public final class Company {

    private final Warehouse penWarehouse;
    private final Warehouse triangleRulerWarehouse;
    private final Warehouse compassWarehouse;
    private final Buffer orderBuffer;
    private final Set<Customer> knownCustomers;

    public Company() {
        orderBuffer = new Buffer();
        //TODO: Exercises 2e and 2i
        this.penWarehouse = new Warehouse(30);
        this.triangleRulerWarehouse = new Warehouse(20);
        this.compassWarehouse = new Warehouse(10); 
        this.knownCustomers = new HashSet<Customer>(); 
    }
	
	/**
	* method which assigns items to their right place in the warehouse
	* @param item item to assign
	*/
    public void handleIncomingItem(final Item item) {
    	if(item.getIdentification().getType().equals(ItemType.PEN)) {
    		if (penWarehouse.getNumberOfItems() < penWarehouse.getCapacity()) {
    			penWarehouse.addItem(item);
    		}
    	} else if (item.getIdentification().getType().equals(ItemType.TRIANGLE_RULER)) {
    		if (triangleRulerWarehouse.getNumberOfItems() < triangleRulerWarehouse.getCapacity()) {
    			triangleRulerWarehouse.addItem(item);
    		}
    	} else if (item.getIdentification().getType().equals(ItemType.COMPASS)) {
    		if (compassWarehouse.getNumberOfItems() < compassWarehouse.getCapacity()) {
    			compassWarehouse.addItem(item);
    		}
    	}	
    	
    }
    
	/**
	* for exercise 2h: (without param customer) assigns item to the Bufferstorage if its in the warehouse
	* for the exercise 2j: gives customer a promotional gift if customer orders an item for the first time
	* @param identification identification for the item 
	* @param customer customer we want to check for
	* @throws IllegalArgumentException if we don't recognize the type of item
	*/
    public void processIncomingOrder(final ItemIdentification identification, final Customer customer) {
        //TODO: Exercises 2h and 2i
    	
    	Warehouse house;
    	ItemType type = identification.getType();
    	switch (type) {
    		case PEN:
    			house = penWarehouse;
    			break;
    		case TRIANGLE_RULER:
    			house = triangleRulerWarehouse;
    			break;
    		case COMPASS:
    			house = compassWarehouse;
    			break;
    		default:
    			throw new IllegalArgumentException("Invalid item type"); 
    	}
    	
    	Optional<Item> item = house.getItem(house.getCompartmentNumberOf(identification).get());
    	
    	if (item.isPresent()) {
    		Item theItem = item.get();
    		house.removeItem( house.getCompartmentNumberOf(theItem.getIdentification()).get() );
    		orderBuffer.bufferItem(theItem);      // assured that it is not empty could also try it instead
    		if (! knownCustomers.contains(customer)) {
    			orderBuffer.bufferItem(getPresent()); // Present for new customers
    			knownCustomers.add(customer);
    		}
    	}
    	// else ignore
     }
	/*@
	  @ ensures \result != null;
	  @ ensures \result.getIdentification().getType() == ItemType.PRESENT;
	  @*/

    /**
     * Generates a marketing present item for exercise 2i.
     *
     * @return A marketing present item.
     */
    private /*@ pure @*/ Item getPresent() {
        ItemType type = ItemType.PRESENT;
        int itemNumber = new Random().nextInt();
        ItemIdentification identification = new ItemIdentification(type, itemNumber);
        return new Item(identification);
    }
	
	/*@
	  @ ensures \old(orderBuffer.isEmpty()) <==> \result.isEmpty();
	  @*/

    /**
     * Takes the next available item for packaging and returns it.
     *
     * @return Optional next available item for packaging, or an empty Optional if there is none.
     */
    public Optional<Item> takeItemForPackaging() {
        if (orderBuffer.isEmpty()) {
            return Optional.empty();
        } else {
            return Optional.of(orderBuffer.releaseItem());
        }
    }

}
