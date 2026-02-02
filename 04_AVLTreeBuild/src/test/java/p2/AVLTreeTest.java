package de.unistuttgart.dsass2022.ex04.p2;

import static org.junit.Assert.*;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;

import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.Timeout;

import de.unistuttgart.dsass2022.ex04.p2.AVLNode;
import de.unistuttgart.dsass2022.ex04.p2.AVLTree;
import de.unistuttgart.dsass2022.ex04.p2.IAVLNode;

public class AVLTreeTest {
	
	public AVLTree<Integer> testTree = new AVLTree<Integer>();

	@Test
	public void testInsertRoot() {
		testTree.insert(13);
		assertTrue(testTree.getRootNode().getValue() == 13);
	}
	
	@Test
	public void testInsertWithoutRotation() {
		testTree.insert(13);
		testTree.insert(7);
		System.out.println(testTree.getRootNode().getLeftChild().getValue());
		assertTrue(testTree.getRootNode().getLeftChild().getValue() == 7);
		assertTrue(testTree.getRootNode().getRightChild() == null);
		
		testTree.insert(15);
		assertTrue(testTree.getRootNode().getRightChild().getValue() == 15);
		
		testTree.insert(10);
		assertTrue(testTree.getRootNode().getLeftChild().getRightChild().getValue() == 10);
		// :)
	}
	
	@Test
	public void testLeftRotation(){
		testTree.insert(13);
        testTree.insert(2);
        testTree.insert(15);
        testTree.insert(3);
        testTree.insert(5);
		assertTrue(testTree.getRootNode().getValue() == 13);
        assertTrue(testTree.getRootNode().getRightChild().getValue() == 15);
        assertTrue(testTree.getRootNode().getLeftChild().getValue() == 3); // FAIL
        assertTrue(testTree.getRootNode().getLeftChild().getLeftChild().getValue() == 2);
        assertTrue(testTree.getRootNode().getLeftChild().getRightChild().getValue() == 5);
	}

	@Test
	public void testRightRotation(){
		testTree.insert(13);
        testTree.insert(5);
        testTree.insert(15);
        testTree.insert(3);
        testTree.insert(2);
		assertTrue(testTree.getRootNode().getValue() == 13);
        assertTrue(testTree.getRootNode().getRightChild().getValue() == 15);
        assertTrue(testTree.getRootNode().getLeftChild().getValue() == 3);
        assertTrue(testTree.getRootNode().getLeftChild().getLeftChild().getValue() == 2);
        assertTrue(testTree.getRootNode().getLeftChild().getRightChild().getValue() == 5);
	}

	@Test
	public void testRightLeftRotation() {
		testTree.insert(13);
        testTree.insert(2);
        testTree.insert(15);
        testTree.insert(5);
        testTree.insert(3);
        assertTrue(testTree.getRootNode().getValue() == 13);
        assertTrue(testTree.getRootNode().getRightChild().getValue() == 15);
        assertTrue(testTree.getRootNode().getLeftChild().getValue() == 3);
        assertTrue(testTree.getRootNode().getLeftChild().getLeftChild().getValue() == 2);
        assertTrue(testTree.getRootNode().getLeftChild().getRightChild().getValue() == 5);
	}

	@Test
	public void testLeftRightRotation(){
		testTree.insert(13);
        testTree.insert(5);
        testTree.insert(15);
        testTree.insert(2);
        testTree.insert(3);
		assertTrue(testTree.getRootNode().getValue() == 13);
        assertTrue(testTree.getRootNode().getRightChild().getValue() == 15);
        assertTrue(testTree.getRootNode().getLeftChild().getValue() == 3);
        assertTrue(testTree.getRootNode().getLeftChild().getLeftChild().getValue() == 2);
        assertTrue(testTree.getRootNode().getLeftChild().getRightChild().getValue() == 5);
	}

}
