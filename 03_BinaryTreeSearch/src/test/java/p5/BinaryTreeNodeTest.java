package de.unistuttgart.dsass2022.ex03.p5;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.Timeout;

public class BinaryTreeNodeTest {
    
    BinaryTreeNode<Integer> nodeOne;
    BinaryTreeNode<Integer> nodeTwo;
    BinaryTreeNode<Integer> nodeThree;
    BinaryTreeNode<Integer> nodeFour;
    BinaryTreeNode<Integer> nodeFive;
    BinaryTreeNode<Integer> nodeSix;
    BinaryTreeNode<Integer> nodeSeven;
    BinaryTreeNode<Integer> nodeEight;
    

@Before
public void beforeTests(){
    nodeOne = new BinaryTreeNode<Integer>();
    nodeTwo = new BinaryTreeNode<>();
    nodeThree = new BinaryTreeNode<>();
    nodeFour = new BinaryTreeNode<>();
    nodeFive = new BinaryTreeNode<>();
    nodeSix = new BinaryTreeNode<>();
    nodeSeven = new BinaryTreeNode<>();
    nodeEight = new BinaryTreeNode<>();

    nodeThree.setValue(5);
    nodeFour.setValue(8);
    
}

@Test
public void ValueTest(){
    nodeOne.setValue(10);
    assertTrue(nodeOne.getValue() == 10);

    nodeTwo.setValue(7);
    assertFalse(nodeTwo.getValue() == 10);

    nodeTwo.setValue(1);
    assertTrue(nodeTwo.getValue() == 1);
    
}

@Test 
public void leftChildTest(){
    nodeOne.setLeftChild(nodeThree);
    assertEquals(nodeOne.getLeftChild(), nodeThree);
    assertNotSame(nodeOne.getLeftChild(), null); 
}

@Test
public void rightChildTest(){
    nodeOne.setRightChild(nodeFour); 
    assertEquals(nodeOne.getRightChild(), nodeFour);
    assertNotSame(nodeOne.getRightChild(), null); 
}
}
