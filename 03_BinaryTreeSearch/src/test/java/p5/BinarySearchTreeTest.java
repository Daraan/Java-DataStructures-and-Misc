package de.unistuttgart.dsass2022.ex03.p5;

import static org.junit.Assert.*;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;

import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.Timeout;


public class BinarySearchTreeTest {
	BinarySearchTree<Integer> baum = new BinarySearchTree<Integer>();
	BinarySearchTree<Integer> baumVoll = new BinarySearchTree<Integer>();
	
	
	
	@Before
	public void beforeTests(){
		baum.insert(0);
		baum.insert(2);
		baum.insert(3);
		baum.insert(1);
		baum.insert(-1);
		baum.insert(-2);
		
		IBinaryTreeNode<Integer> node = baum.getRootNode();
		
		System.out.println("Wurzel: " + baum.getRootNode().getValue());
		System.out.println("Links" +  node.getLeftChild().getValue() + "   Rechts " + node.getRightChild().getValue());
		
		baumVoll.insert(0);
		baumVoll.insert(-3);
		baumVoll.insert(3);
		baumVoll.insert(-1);
		baumVoll.insert(-4);
		baumVoll.insert(1);
		baumVoll.insert(4);
	}
	    

	@Test
	public void inOrderTest(){
	    Iterator<Integer> iter = baum.iterator(TreeTraversalType.INORDER);
	    
	    
	    Integer val;
    	val = iter.next();
    	assertTrue(val == -2);
    	val = iter.next();
    	assertTrue(val == -1);
    	
    	val = iter.next();
    	assertTrue(val == 0);
    	
    	val = iter.next();
    	assertTrue(val == 1);
    	
    	val = iter.next();
    	assertTrue(val == 2);
    	
    	val = iter.next();
    	assertTrue(val == 3);
	    
	}
	
	
	@Test
	public void preOrderTest(){
	    Iterator<Integer> iter = baum.iterator(TreeTraversalType.PREORDER);
	    
	    System.out.println("PreOrder");
	    
	    while (iter.hasNext()) {
	    	System.out.println(iter.next());
	    }
	 
	}
	
	@Test
	public void postOrderTest(){
	    Iterator<Integer> iter = baum.iterator(TreeTraversalType.POSTORDER);
	    
	    System.out.println("-------PostOrder-----------");
	    
	    while (iter.hasNext()) {
	    	System.out.println(iter.next());
	    }
	}
	
	@Test
	public void levelOrderTest(){
	    Iterator<Integer> iter = baum.iterator(TreeTraversalType.LEVELORDER);
	    
	    System.out.println("-------LEVELOrder-----------");
	    
	    while (iter.hasNext()) {
	    	System.out.println(iter.next());
	    }
	}
	
	@Test
	public void full(){
		assertFalse(baum.isFull());
		assertTrue(baumVoll.isFull());
	}
	
	
}
