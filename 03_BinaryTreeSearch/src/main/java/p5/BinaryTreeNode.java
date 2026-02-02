package de.unistuttgart.dsass2022.ex03.p5;

public class BinaryTreeNode<T extends Comparable<T>> implements IBinaryTreeNode<T> {

	private IBinaryTreeNode<T> leftChild;
	private IBinaryTreeNode<T> rightChild;
	private T value;
	
	public BinaryTreeNode() {
		this.leftChild = null;
	    this.rightChild = null;
		this.value = null; 
	}

	@Override
	public void setValue(T val) {
		this.value = val;
	}

	@Override
	public T getValue() {
		return value;
	}

	@Override
	public void setLeftChild(IBinaryTreeNode<T> left) {
		this.leftChild = left;
		
	}

	@Override
	public IBinaryTreeNode<T> getLeftChild() {
		return leftChild;
	}

	@Override
	public void setRightChild(IBinaryTreeNode<T> right) {
		this.rightChild = right;
	}

	@Override
	public IBinaryTreeNode<T> getRightChild() {
		return rightChild;
	}


}
