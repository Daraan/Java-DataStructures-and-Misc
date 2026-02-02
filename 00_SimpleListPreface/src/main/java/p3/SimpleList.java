package de.unistuttgart.dsass2022.ex00.p3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

public class SimpleList<T extends Comparable<T>> implements ISimpleListIterable<T> {

	/** Do not modify the existing methods and signatures */
	private final List<T> list;

	public SimpleList() {
		list = new ArrayList<T>();
	}

	@Override
	public void append(T element) {
		list.add(element);
	}

	@Override
	public int getSize() {
		return list.size();
	}

	@Override
	public T getElement(int index) {
		return list.get(index);
	}

	@Override
	public Iterator<T> iterator() {
		return new SimpleListIterator(this);
	}

	@Override
	public Iterator<T> skippingIterator(int numberSkippedElements) {
		if (numberSkippedElements < 0) {
			throw new IllegalArgumentException("numberSkippedElements must be positive.");
		}
		return new SimpleListSkippingIterator(this, numberSkippedElements);
	}
	
	private class SimpleListIterator<E> implements Iterator {

		private int pos;
		private SimpleList list;
		
		public SimpleListIterator(SimpleList slist) {
			this.list = slist;  // object to iterate over
			pos = -1;  			// current index position
		}
		
		@Override
		public boolean hasNext() {
			return pos+1 < list.getSize(); // next position is smaller than the contents
		}

		@Override
		public Object next() {
			pos++;
			//System.out.println(pos);
			return list.getElement(pos);
		}
		
		@Override
		public void remove() {
			throw new UnsupportedOperationException("remove");
		}
	}
	
	private class SimpleListSkippingIterator<E> implements Iterator {
		private int numberSkippedElements;
		private SimpleList list;
		private int pos;
		
		public SimpleListSkippingIterator(SimpleList<T> slist, final int numberSkippedElements) {
			if (numberSkippedElements < 0) {
				throw new IllegalArgumentException("numberSkippedElements must be positive.");
			}
			this.numberSkippedElements = numberSkippedElements;
			this.list = slist;
		}
		

		@Override
		public boolean hasNext() {
			return pos+1 + numberSkippedElements < list.getSize(); // TODO conflict if pos 0 should be returned and condition is still wrong.
		}

		@Override
		public Object next() {
			pos += numberSkippedElements;
			return list.getElement(pos);
		}
		
		@Override
		public void remove() {
			throw new UnsupportedOperationException("remove");
		}

		
	}	
	
}
