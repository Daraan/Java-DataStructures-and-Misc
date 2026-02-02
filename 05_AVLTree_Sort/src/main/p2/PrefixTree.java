package de.unistuttgart.dsass2022.ex05.p2;

import java.util.Iterator;
import java.util.Set;

public class PrefixTree implements IPrefixTree {
	IPrefixTreeNode root;
	int size;

	public PrefixTree(){
		root = null;
		size = 0;
	}
	

	/*
	 * 	 * Hints:
	 * - Its a good option to implement this method in a recursive way
	 * - Note that there is a special case when you insert a word into an empty tree
	 * - Using the method String.substring may be helpful, read the documentation (https://docs.oracle.com/javase/7/docs/api/java/lang/String.html)
	 * - You don't need to care about Epsilon-transitions 
	 */
	@Override
	public void insert(String word) {
		// TODO: Beachten Sie fur ¨ insert den Spezialfall, falls ein Wort in einen
		// leeren Baum eingefugt wird
		IPrefixTreeNode theNew = new PrefixTreeNode();
		if (root == null) {
			root = theNew;
		}
		if (root.insert(word)) // successfull inserted / no doubles.
			size++;	

	}

	// Returns the amount of strings which are saved in the prefix tree
	@Override
	public int size() {
		return size;
	}

}
