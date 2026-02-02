package de.unistuttgart.iste.sqa.pse.sheet10.homework.exercise2;

import java.util.ArrayDeque;
import java.util.Queue;

/**
 * Represents a buffer for temporary storage of items.
 * 
 * @author Lisa Herrmann, Mark Reissenberger, Daniel Sperber
 * @version 21.01.2022; 
 * 
 */
public final class Buffer {

	private final Queue<Item> waitingQueue;
	
	//constructor 
    public Buffer() {
    	waitingQueue = new ArrayDeque<Item>(); 
    }
    
    /**
     * Adds an item to the waiting Queue.
     * 
     * @param item the item that is added to the queue
     */
    public void bufferItem(final Item item) {
    	waitingQueue.offer(item); 
    }
    
    /**
     * Removes an item from the waiting Queue.
     * 
     * @return releasedItem The item which is being removed from the queue
     */
    public Item releaseItem() {
    	Item releasedItem = waitingQueue.peek();
    	if (releasedItem.equals(null)) {
    		throw new IllegalStateException("Lager ist leer :(");
    	}
    	waitingQueue.poll();
        return releasedItem;      
    }
    
    /**
     * Checks whether waitingQueue is empty or not.
     * 
     * @return true if waitingQueue is empty
     * @return false if it is not
     */
    public boolean isEmpty() {
        return waitingQueue.isEmpty();
    }

}
