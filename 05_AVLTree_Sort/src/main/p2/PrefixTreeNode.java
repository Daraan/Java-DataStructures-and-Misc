package de.unistuttgart.dsass2022.ex05.p2;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

public class PrefixTreeNode implements IPrefixTreeNode{
	//(╬▔皿▔)╯___*( ￣皿￣)/#____┌( ಠ_ಠ)┘ᕦ(ò_óˇ)ᕤ
	String prefix;
	Map<String, IPrefixTreeNode> childrensMap;
	int skippedChars;
	
	
	public PrefixTreeNode() {
		prefix = null;
		childrensMap = new HashMap<String, IPrefixTreeNode>(); // outgoing edges are keyed by one char
	}
	

	@Override
	public void setPrefix(String prefix) {
		this.prefix = prefix;
		skippedChars = prefix.length();
	}

	@Override
	public String getPrefix() {
		return prefix;
	}

	@Override
	public Set<String> getNext() {
		return childrensMap.keySet();
	}

	@Override
	public void setNext(String string, IPrefixTreeNode node) {
		assert string.length() == 1;
		childrensMap.put(string, node);
	}


	@Override
	public IPrefixTreeNode getNode(String string) {
		return childrensMap.get(string);
	}


	@Override
	public void removeChildren() {
		childrensMap = new HashMap<String, IPrefixTreeNode>();
	}
	
	/**
	 * 
	 */
	private String longestPrefix(String word1, String word2) {
		int i = 0;
		int m = Math.min(word1.length(), word2.length());
		while (i<m && word1.charAt(i) == word2.charAt(i)) {
			i++;
		}
		return word1.substring(0, i);
	}
	
	
	public boolean insert(String subword) {
		//System.out.println("Inserting :" +subword);
		if (this.prefix == null) {   // on rootnode, todo more efficient to move this to Tree.insert
			setPrefix(subword);
			return true; 
		}
		/*if (subword.isEmpty()) {
			throw new IllegalArgumentException("Can't insert an empty string."); // why not?
		}*/
		if (subword.equals(getPrefix())) {
			return false; // is identical word todo: add end note or is already inserted.
		}
		Set<String> prefixes = this.getNext();
		
		// Has no children, need to split.
		if (prefixes.size() == 0) {
			// TODO: Should be mergable with code below.
			//System.out.println("No children splitting node.");
			// Has no children
			// Split into two
			String currentWord = getPrefix();
			String newPrefix   = longestPrefix(subword, currentWord);
			subword     = subword.substring(newPrefix.length());  // Slice away prefix Datenbankmodelle -> modelle
			currentWord = currentWord.substring(newPrefix.length());
			// todo: if subword or currentWord empty
			// => then insert end node.
			IPrefixTreeNode node1 = new PrefixTreeNode();
			IPrefixTreeNode node2 = new PrefixTreeNode();
			// Create edges with first letter
			try{
				setNext(subword.substring(0, 1), node1);
				setNext(currentWord.substring(0, 1), node2);
			}
			catch (java.lang.StringIndexOutOfBoundsException e) {
				System.out.println("WARNING: Need to insert end node here! - Not Implemented.");
				throw e;
			}
			// Slice away edge char, might be empty.
			node1.setPrefix(subword.length()     > 1? subword.substring(1)     : "");
			node2.setPrefix(currentWord.length() > 1? currentWord.substring(1) : "");
			this.setPrefix(newPrefix);
			return true;
		}
		// subword starts with my prefix, slice it away
		// if this Node is Dat
		// Datenbanksystem becomes now enbanksystem
		/*String commonPrefix = longestPrefix(subword, this.getPrefix());
		System.out.println("Before "+subword + " prev: " + getPrefix());
		subword = subword.substring(this.skippedChars);
		if (subword.length() == 0) {
			// Should not happen here -> Insert endnote.
			throw new IllegalArgumentException("Need an End node here. Word Matches Prefix");
		}*/

		// ELSE create new edge 
		// Dat -a -e -u
		// OR split this prefix
		// Daten -> Dat -e -a
		// Depends if COMMON prefix is the same or not.
		String commonPrefix = longestPrefix(subword, this.getPrefix());
		subword = subword.substring(commonPrefix.length());   // Slice away the prefix
		if (commonPrefix.equals(this.getPrefix())) {
			System.out.println("Prefix is qual" + commonPrefix + "  " + subword);
			// Check if edge to next node exists else create it
			// Check if edge is already present (e)nbanksystem
			IPrefixTreeNode nextNode = getNode(subword.substring(0,1));
			if (nextNode != null) {
				return nextNode.insert(subword.substring(1)); // Slice away first char, do recursion
			}
			// Just create a new edge, To Dat -e -a add -u
			IPrefixTreeNode newChild = new PrefixTreeNode();
			childrensMap.put(subword.substring(0, 1), newChild); // new edge with the first character
			newChild.setPrefix(subword.length() > 1? subword.substring(1) : ""); // Word might be empty after removing first char
			return true;
		}
		// Get difference of old to current Node: Datenbank -> Dat+enbank
		String prefixDifference = getPrefix().substring(commonPrefix.length());
		// The common prefix is shorter then the current prefix
		this.setPrefix(commonPrefix); // Shorten Prefix
		// Datenbank + Datum => Dat 
		// Careful to move current children!!!
		System.out.println("Before: " + subword);
		
		// Create two branches
		IPrefixTreeNode newBranchNode = new PrefixTreeNode(); // Contains the new word
		IPrefixTreeNode oldBranchNode = new PrefixTreeNode(); // will contain the children of this node
		newBranchNode.setPrefix(subword.length() > 1? subword.substring(1) : "");
		oldBranchNode.setPrefix(prefixDifference.length() > 1? prefixDifference.substring(1) : ""); // Difference of oldPrefix to new: Dat-e-[nbank], can be empty.
		
		// move current children to oldBranchNode
		oldBranchNode.replaceChildren(this.childrensMap);
		this.removeChildren();	 		// Replace children with new empty map
		// two branches as children
		setNext(prefixDifference.substring(0, 1), oldBranchNode); // Dat-(e)-nbank
		setNext(subword.substring(0, 1), newBranchNode);
		return true;
	}
	
	public void replaceChildren(Map<String, IPrefixTreeNode> newChildren) {
		this.childrensMap = newChildren;
	}
	

}
