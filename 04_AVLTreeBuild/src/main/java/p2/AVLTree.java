package de.unistuttgart.dsass2022.ex04.p2;

import java.util.Stack;

public class AVLTree<T extends Comparable<T>> implements IAVLTree<T> {

	private volatile IAVLNode<T> root;
	private IAVLNode<T> currentNode;

	public AVLTree() {
		this.root = new AVLNode<T>();
		this.currentNode = null;
	}

	private IAVLNode<T> rotateLeft( IAVLNode<T> currentNode){
		IAVLNode<T> tmp = currentNode.getRightChild();
		currentNode.setRightChild(currentNode.getRightChild().getLeftChild());
		tmp.setLeftChild(currentNode);
		return tmp; 
	}

	private IAVLNode<T> rotateRight( IAVLNode<T> currentNode){
		IAVLNode<T> tmp = currentNode.getLeftChild();
		currentNode.setLeftChild(currentNode.getLeftChild().getRightChild());
		tmp.setRightChild(currentNode);
		return tmp; 
	}

	@Override
	public void insert(T t) {	
		if (root.getValue() == null) {
			root.setValue(t);
			return;
		}
		this.currentNode = root;
		currentNode = root;
		IAVLNode<T> valueNode;
		Stack<IAVLNode<T>> parents = new Stack<IAVLNode<T>>();
		Stack<Boolean> wentLeft = new Stack<Boolean>();
		
		while (true) {
		    parents.add(currentNode);
			if(t.compareTo(currentNode.getValue()) == 0){ // schon vorhanden
				return; 
			} // else
			
			if (t.compareTo(currentNode.getValue()) < 0) { // nach links gehen
				wentLeft.add(true);
				if(currentNode.getLeftChild() == null){
					valueNode = new AVLNode<T>();
					valueNode.setValue(t);
					currentNode.setLeftChild(valueNode);
					currentNode.setBalance(currentNode.getBalance() - 1);
					break;
				} else {
					currentNode = currentNode.getLeftChild();
					continue;
				}
			} else { //nach rechts gehen
				wentLeft.add(false);
				if(currentNode.getRightChild() == null){
					valueNode = new AVLNode<T>();
					valueNode.setValue(t);
					currentNode.setRightChild(valueNode);
					currentNode.setBalance(currentNode.getBalance() + 1);
					break;
				} else {
					currentNode = currentNode.getRightChild();
					continue;
				}
			}
		}
		//TODO: check balance bei allen Elternknoten von valueNode		
		//TODO: Rebalance...
		//TODO: FAIL Balance of parents is not recalculated
		// Walk through tree bottom to top... fuck iteratively....
		while (!parents.isEmpty()) {
			currentNode  = parents.pop();
			boolean left = wentLeft.pop();			
			boolean rebalance;
			IAVLNode<T> tmp;
			if (left) {
				rebalance = (currentNode.getBalance() < -1); 
				if (rebalance) {
					
					if(currentNode.getLeftChild().getBalance() == -1) {
						tmp = rotateRight(currentNode);
						tmp.getRightChild().setBalance(0);
					} else {
						int b = currentNode.getLeftChild().getRightChild().getBalance();
						currentNode.setLeftChild(rotateLeft(currentNode.getLeftChild()));
						tmp = rotateRight(currentNode);
						
						tmp.getLeftChild().setBalance((b == -1) ? 1 : 0);
						tmp.getRightChild().setBalance((b == 1) ? -1 : 0);
					}
					tmp.setBalance(0);
					rebalance = false;
					continue;
					
				}
			} else {
				rebalance = (currentNode.getBalance() > 1); 
				if (rebalance) {
					
					if(currentNode.getRightChild().getBalance() == -1) {
							tmp = rotateLeft(currentNode);
							tmp.getLeftChild().setBalance(0);
					} else {
						int b = currentNode.getRightChild().getLeftChild().getBalance();
						currentNode.setRightChild(rotateRight(currentNode.getRightChild()));
						tmp = rotateLeft(currentNode);
						tmp.getRightChild().setBalance((b == 1) ? -1 : 0);
						tmp.getLeftChild().setBalance((b == -1) ? 1 : 0);
					}
					tmp.setBalance(0);
					rebalance = false;
					continue;
						
					}
				
			}
		}
	}

	@Override
	public IAVLNode<T> getRootNode() {
		return this.root;
	}


}
