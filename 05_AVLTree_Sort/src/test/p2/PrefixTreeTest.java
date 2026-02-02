package de.unistuttgart.dsass2022.ex05.p2;

import static org.junit.Assert.assertTrue;

import java.util.Iterator;

import org.junit.Before;
import org.junit.Test;

public class PrefixTreeTest {
	public PrefixTree testTree = new PrefixTree();

	@Before
	public void setUp() throws Exception {
	}

	
	@Test
	public void test() {
		assertTrue(testTree.size() == 0);
	}
	
	@Test
	public void insert1() {
		testTree.insert("Datenbanksystem");
		assertTrue(testTree.size() == 1);
	}

	
	@Test
	public void insertdouble() {
		testTree.insert("Datenbanksystem");
		assertTrue(testTree.size() == 1);
		testTree.insert("Datenbanksystem");
		assertTrue(testTree.size() == 1);
	}
	
	@Test
	public void insertMore() {
		testTree.insert("Datenbanksystem");
		assertTrue(testTree.size() == 1);
		testTree.insert("Datenbanken");
		assertTrue(testTree.size() == 2);
		assertTrue(testTree.root.getPrefix().equals("Datenbank"));
		testTree.insert("Datum");
		assertTrue(testTree.size() == 3);
		assertTrue(testTree.root.getPrefix().equals("Dat"));
		assertTrue(testTree.root.getNode("u").getPrefix().equals("m"));
		assertTrue(testTree.root.getNode("e").getPrefix().equals("nbank"));
		assertTrue(testTree.root.getNode("e").getNode("s").getPrefix().equals("ystem")); // Datenbanksystem
		testTree.insert("Datenbankmodelle");
		assertTrue(testTree.size() == 4);
		assertTrue(testTree.root.getNode("e").getNode("m").getPrefix().equals("odelle"));
		testTree.insert("Database");
		assertTrue(testTree.size() == 5);
		testTree.insert("Datenbankmodelle");
		assertTrue(testTree.size() == 5);
		assertTrue(testTree.root.getNode("a").getPrefix().equals("base"));
		testTree.insert("Datenbanksprache");
		assertTrue(testTree.root.getNode("e").getNode("s").getPrefix().equals(""));
		assertTrue(testTree.root.getNode("e").getNode("s").getNode("y").getPrefix()
				           .equals("stem"));
		assertTrue(testTree.root.getNode("e").getNode("s").getNode("p").getPrefix()
		           .equals("rache"));
		
		testTree.insert("Neuheit");
		assertTrue(testTree.root.getNode("D").getNode("e").getNode("s").getNode("p").getPrefix()
		           .equals("rache"));
		assertTrue(testTree.root.getNode("N").getPrefix().equals("euheit"));
		// That will need an epsilon node for Datenbanksystem splitting.
		//testTree.insert("Datenbanksysteme");
		//assertTrue(testTree.root.getNode("D").getNode("e").getNode("s").getNode("y").getNode("e").
		//		getPrefix().equals(""));		
	}
	
}
