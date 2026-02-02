package de.unistuttgart.dsass2022.ex06.p2;

import java.util.ArrayList;

public class main {

	public static void main(String[] args) {
		System.out.println("Node List");
		WeightedGraph<Integer, Integer> graphTwo = new WeightedGraph<>();
		ArrayList<Integer> nodeList = new ArrayList<>();
		nodeList.add(6);
		nodeList.add(11);
		nodeList.add(2);
		nodeList.add(2);
		nodeList.add(3); 
		nodeList.add(0);
		nodeList.add(3);
		nodeList.add(1);
		nodeList.add(4);
		nodeList.add(6);
		nodeList.add(1);
		nodeList.add(1);
		nodeList.add(2);
		nodeList.add(3);
		nodeList.add(5);
		nodeList.add(3);
		nodeList.add(2);
		nodeList.add(4);
		nodeList.add(5);
		
		graphTwo.createFromNodeList(nodeList);
		System.out.println(graphTwo.adjacencyList.toString());
		
		
		System.out.println("Return Node list");
		ArrayList<Integer> nodeList2 = graphTwo.toNodeList();
		System.out.println(nodeList2.toString());
		
		System.out.println("-----Edge List------");
		WeightedGraph<Integer,Integer> graph = new WeightedGraph<>();
		ArrayList<Integer> edgeList = new ArrayList<>();
		edgeList.add(5);
		edgeList.add(7);
		
		edgeList.add(1);
		edgeList.add(2);

		edgeList.add(1);
		edgeList.add(3);

		edgeList.add(1);
		edgeList.add(5);

		edgeList.add(2);
		edgeList.add(1);
	
		edgeList.add(2);
		edgeList.add(2);

		edgeList.add(4);
		edgeList.add(5);

		edgeList.add(5);
		edgeList.add(4);

		System.out.println("Original List");
		System.out.println(edgeList);
		
		graph.createFromEdgeList(edgeList);
		System.out.println(graph.adjacencyList.toString());
		
		
		System.out.println("Revert List");
		ArrayList<Integer> edgeList2 = graph.toEdgeList();
		System.out.println(edgeList2.toString());

		System.out.println("Exceptiontest:");
		ArrayList<Integer> secondEdgeList = new ArrayList<>();
		secondEdgeList.add(2);
		secondEdgeList.add(2);
		secondEdgeList.add(1);
		secondEdgeList.add(1);
		secondEdgeList.add(1);
		secondEdgeList.add(2);
		graph.createFromEdgeList(secondEdgeList);
		
				
	}

}
