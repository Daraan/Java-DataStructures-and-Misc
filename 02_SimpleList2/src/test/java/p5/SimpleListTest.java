package de.unistuttgart.dsass2022.ex02.p5;

import static org.junit.Assert.*;

import java.util.ArrayList;

import org.junit.*;

public class SimpleListTest {

    SimpleList<Integer> testList;
    SimpleList<Integer> testListEmpty;
    SimpleList<Integer> testListSingle;
    SimpleList<Integer> testListDouble;

    @Before
    public void doBeforeTest(){
        testList = new SimpleList<>(); 
        testList.prepend(8); // 4
        testList.prepend(6);
        testList.prepend(3);
        testList.prepend(11);
        testList.prepend(10); // 0
        
        testListEmpty = new SimpleList<>(); 
        
        testListSingle = new SimpleList<>();
        testListSingle.prepend(6);
        
        testListDouble = new SimpleList<>();
        testListDouble.prepend(8);
        testListDouble.prepend(3);
    }

    @Test
    public void testGetSize(){
        assertEquals(testList.getSize(), 5);

    }

    @Test
    public void testPrepend(){
        testList.prepend(0);
        assertEquals(testList.getSize(), 6);
        testList.prepend(2);
        testList.prepend(3);
        assertEquals(testList.getSize(), 8);


    }

    @Test
    public void testGetElement(){
        assertTrue(testList.getElement(0).equals(10));
        assertTrue(testList.getElement(3).equals(6));
    }

    @Test (expected = IndexOutOfBoundsException.class)
    public void testGetElementException(){
        testList.getElement(6);
    }

    @Test
    public void testSort(){
        testList.sort();
        assertTrue(testList.getElement(0).equals(3));
        assertTrue(testList.getElement(1).equals(6));
        assertTrue(testList.getElement(2).equals(8));
        assertTrue(testList.getElement(3).equals(10));
        assertTrue(testList.getElement(4).equals(11)); 
		for (int i = 0; i < 5; i++) {
			System.out.println(testList.getElement(i) + " ");
		}
		testListEmpty.sort();
		testListSingle.sort();
		assertTrue(testListSingle.getElement(0).equals(6));
		testListDouble.sort();
		assertTrue(testListDouble.getElement(0).equals(3));
		assertTrue(testListDouble.getElement(1).equals(8));
    }
}
