package de.unistuttgart.dsass2022.ex04.p2;

import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class AVLNode<T extends Comparable<T>> implements IAVLNode<T> {
	
	private T value;
	private IAVLNode<T> leftChild;
	private IAVLNode<T> rightChild;
	private int balance;
	
	public AVLNode() {
		value = null;
		leftChild = null;
		rightChild = null;
		balance = 0;
	}

	@Override
	public void setValue(T val) {
		this.value = val;
	}

	@Override
	public T getValue() {
		return this.value;
	}

	@Override
	public void setLeftChild(IAVLNode<T> left) {
		this.leftChild = left;
	}

	@Override
	public IAVLNode<T> getLeftChild() {
		return this.leftChild;
	}
	
	@Override
	public void setRightChild(IAVLNode<T> right) {
		this.rightChild = right;
	}

	@Override
	public IAVLNode<T> getRightChild() {
		return this.rightChild;
	}

	@Override
	public void setBalance(int bal) {
		this.balance = bal;
	}

	@Override
	public int getBalance() {
		return this.balance;
	}

	/*
	public Set<T> intersect(Set<T> s) {
		TreeSet<T> newSet = new TreeSet<T>();
		Iterator<T> i = s.iterator();
		while (i.hasNext()){
			T next = i.next();
			if (s.contains(next)) {
				newSet.add(next);
			}
		}
		return newSet;
	}*/
	
	
}

