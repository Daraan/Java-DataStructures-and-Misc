package de.unistuttgart.dsass2022.ex03.p5;

import java.util.Iterator;
//START SOLUTION
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

//import org.junit.Test;

public class BinarySearchTree<T extends Comparable<T>> implements IBinarySearchTreeIterable<T> {

	private volatile IBinaryTreeNode<T> root;
	private final IBinaryTreeNode<T> nullNode;

	public BinarySearchTree() {
		this.root = null;
		this.nullNode = new BinaryTreeNode<T>();
	}

	/**
	 * Inserts a node with the given element into the binary search tree.
	 * If the tree already contains this element, discard the insertion.
	 * 
	 * @param t the element to be inserted
	 */
	@Override
	public void insert(T t) {
		this.root = this.insert(this.root, t);
	}

	private IBinaryTreeNode<T> insert(IBinaryTreeNode<T> node, T t) {
		if (node == null) {
			IBinaryTreeNode<T> newNode = new BinaryTreeNode<>();
			newNode.setValue(t);
			return newNode;
		}
		if (t.compareTo(node.getValue()) < 0) {
			node.setLeftChild(this.insert(node.getLeftChild(), t));
		} else if (t.compareTo(node.getValue()) > 0) {
			node.setRightChild(this.insert(node.getRightChild(), t));
		}
		return node;
	}

	@Override
	public IBinaryTreeNode<T> getRootNode() {
		return this.root;
	}

	@Override
	public boolean isFull() {
		BinarySearchTreeIterator<T> iter = iterator(TreeTraversalType.PREORDER);
		IBinaryTreeNode<T> node;
								
		while (iter.hasNext()) {
			node = iter.nextNode();
			// Assure 0, or 2 children
			if (node.getLeftChild() != null && node.getRightChild() != null) {
				continue;
			} else if(node.getLeftChild() == null && node.getRightChild() == null){
				continue;
			} else{
				return false;
			}
		}
		return true;
		
	}

	@Override
	public  BinarySearchTreeIterator<T> iterator(TreeTraversalType traversalType) {
		return new BinarySearchTreeIterator(traversalType);
	}
	
	// -----
	
	private class BinarySearchTreeIterator<E extends Comparable<T>> implements Iterator {
		private final TreeTraversalType traversalType;
		java.util.Queue<IBinaryTreeNode<T>> qu = 
				new LinkedList<IBinaryTreeNode<T>>();
		java.util.Stack<IBinaryTreeNode<T>> st =
				new java.util.Stack<IBinaryTreeNode<T> >();
		
		
		public BinarySearchTreeIterator(TreeTraversalType traversalType) {
			this.traversalType = traversalType;
			if (traversalType != TreeTraversalType.LEVELORDER)
				st.push(getRootNode());
			else
				qu.add(getRootNode());
		}

		/**
		* @returns node, that comes next in in-order-traversal.
		*/
		private IBinaryTreeNode<T> nextInOrder(){
			IBinaryTreeNode<T> node = st.pop();
			
			while (node != null) {
				st.push(node.getRightChild());
				st.push(node);
				node = node.getLeftChild();
			}
			// node == null !!!!
			return st.pop();
		}
		
		/**
		* @returns node, that comes next in post-order-traversal.
		*/
		private IBinaryTreeNode<T> nextPostOrder(){
			IBinaryTreeNode<T> node = st.pop();

			if(node.getLeftChild() != null){
				st.push(node.getLeftChild());
			}
			if(node.getRightChild() != null){
				st.push(node.getRightChild());
			}
			return node;
		}
		

		/**
		* @returns node, that comes next in pre-order-traversal.
		*/
		private IBinaryTreeNode<T> nextPreOrder(){
			IBinaryTreeNode<T> node = st.pop();
			
			if(node.getRightChild() != null){
				st.push(node.getRightChild());
			}
			if(node.getLeftChild() != null){
				st.push(node.getLeftChild());
			}
			
			return node;
		}
		
		/**
		* @returns node, that comes next in next-level-order-traversal.
		*/
		private IBinaryTreeNode<T> nextLevelOrder(){
			IBinaryTreeNode<T> node = qu.remove();
			if (node.getLeftChild() != null){
				qu.add(node.getLeftChild());
			}
			if (node.getRightChild() != null){
				qu.add(node.getRightChild());
			}
			return node;	
		}
		
		
		// -------------
		
		@Override
		public boolean hasNext() {
			if (traversalType != TreeTraversalType.LEVELORDER)
				return !st.isEmpty();
			return !qu.isEmpty();
		}
		
		/**
		* @returns node which is next in the chosen order.
		*/
		public IBinaryTreeNode<T> nextNode() {
			switch (traversalType) {
				case INORDER    : return nextInOrder();
				case PREORDER   : return nextPreOrder();
				case POSTORDER  : return nextPostOrder();
				case LEVELORDER : return nextLevelOrder();
			}
			throw new IllegalArgumentException("Wrong traversal type.");
		}
		
		
		@Override
		public T next() {
			return nextNode().getValue();
		}
		
		@Override
	    public void remove() {
	        throw new UnsupportedOperationException("This operation is not supported!");
	    }
		
		
	}

}
