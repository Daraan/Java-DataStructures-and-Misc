package de.unistuttgart.dsass2022.ex02.p5;

public class SimpleListNode<T extends Comparable<T>> implements ISimpleListNode<T>{
	// Node: [element, pointer]
	// Einfach verkettete Liste [pointer]---> Node 1: [element, pointer]---> Node 2: [element, pointer]--->...null
	T element;
	ISimpleListNode<T> nextNode;
	
	public SimpleListNode (T element) {
		this.element = element;   // Save element
		nextNode = null;          // No next Node
	}

	@Override
	public T getElement() {
		return element;
	}

	@Override
	public void setElement(T element) {
		this.element = element;
	}

	@Override
	public ISimpleListNode<T> getNext() {
          return nextNode;
	}

	@Override
	public void setNext(ISimpleListNode<T> node) {
		nextNode = node;
	}

}
