package de.unistuttgart.dsass2022.ex02.p5;

public class SimpleList<T extends Comparable<T>> implements ISimpleList<T> {
	// Einfach verkettete Liste 
	/* SimpleList [pointer]---> 
	 *     Node 1[1. element, pointer]---> Node 2 [2. element, pointer]--->...[last element, null]
	 * 
	 * */
	
	ISimpleListNode<T> firstNode;
	
	public SimpleList() {
		firstNode = null;
	}
	
	@Override
	/**
	 *@return size of the list as an integer
	 */
	public int getSize() {
		if (firstNode == null)
			return 0;
       ISimpleListNode<T> node = firstNode;
       int size = 1;
       node = node.getNext();
       while ( node != null) {
    	   size++;
    	   node = node.getNext();
       }
       return size;
	}

	
	// List [null]
	// List [pointer zu A] --> A[element, null]
	// List [pointer zu B] --> B[element, pointer zu A]---> A[element, null]
	// ...
	@Override
	/**
	 * Prepends an element at the start of the list.
	 * I.e. the new element becomes element 0
	 * 
	 * @param element Element to be appended
	 */
	public void prepend(T element) {
		SimpleListNode<T> newStart = new SimpleListNode<T>(element); // Create new start node
		if (firstNode == null) {         // If List is empty
			firstNode = newStart;        // Init it with first element
		} else {
			newStart.setNext(firstNode); // link new Node with old
			firstNode = newStart;
		}
	}

	@Override
	/**
	 * Returns the element at the specified position.
	 * 
	 * @param index Index of the element (starting from 0)
	 * @throws IndexOutOfBounds if the given index is out of range
	 */
	public T getElement(int index) {
		if (index < 0)
			throw new IllegalArgumentException("Index can not be neagtive.");
		ISimpleListNode<T> node = firstNode;
		
		// node[i]
		for ( int i = 0; i < index ; i++) {   // Get next nodes until index is reached.	
			try {
				node = node.getNext(); 		  // Might return null if index to great.
			}
			catch (NullPointerException e) {
				// if the size is empty node is null
				// or node.getNext() might be null, a second iteration would throw an error.
				throw new IndexOutOfBoundsException(index);
			}
		}
		
		if (node == null )         // if the iteration was successfull but getNext was null
			throw new IndexOutOfBoundsException(index);
		return node.getElement();  // get element of node[index]	
	}
	
	@Override
	/**
	 * This method sorts your list.
	 * It should use Bubble Sort, but not use any access on the list via an index,
	 * i.e. it MUST NOT use the method getElement(). It should therefore avoid the problems
	 * you stated in "Aufgabe 5 a)".
	 */
	public void sort() {
		ISimpleListNode<T> nodeBefore; // Before A
		ISimpleListNode<T> nodeA = firstNode;
		if (nodeA == null)
			return; // List is Empty
		
		ISimpleListNode<T> nodeB = nodeA.getNext();
		if (nodeB == null)
			return; // List has only one element
		
		ISimpleListNode<T> nodeC; // If we swap X-A-B-C to X-B-A-C
		
		boolean isSorted ; // This to false if we made one swap
		do {
			isSorted = true;
			// Do first Node - that needs link to this object
			nodeA = firstNode;     // reset to start.
			nodeB = firstNode.getNext();
			T a = nodeA.getElement();
			T b = nodeB.getElement();
			if ( a.compareTo(b) > 0 ) { // a > b
				firstNode = nodeB;
				nodeC = nodeB.getNext(); // X-A-B-C => X-B-A-C
				nodeB.setNext(nodeA);
				nodeA.setNext(nodeC);
			}
			nodeBefore = nodeA;
			nodeA = nodeB;  // Move one Node forward
			nodeB = nodeB.getNext();
			// Do sort for the rest of the list
			while (nodeB != null) {
				a = b;
				b = nodeB.getElement();
				
				if ( a.compareTo(b) > 0 ) { // a > b
					nodeBefore.setNext(nodeB);
					nodeC = nodeB.getNext();
					nodeB.setNext(nodeA);   // Before-A-B-C => Before-B-A-C
					nodeA.setNext(nodeC);
					isSorted = false;
				}
				nodeBefore = nodeA;
				nodeA = nodeB;  // Move one Node forward
				nodeB = nodeB.getNext();
			}
		} while ( !isSorted);
		
	}

	

}
