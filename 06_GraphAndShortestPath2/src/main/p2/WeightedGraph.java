package de.unistuttgart.dsass2022.ex06.p2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

import org.apache.batik.css.parser.DefaultDirectAdjacentSelector;

public class WeightedGraph<N,E> implements IWeightedGraph<N,E> {

	private int numNodes;
	private int numEdges;
	public HashMap<Integer, ArrayList<IEdge<E>>> adjacencyList;
	
	/**
	 * Initializes an empty graph without nodes and edges.
	 */
	public WeightedGraph() {
		this.numNodes = 0;
		this.numEdges = 0;
		this.adjacencyList = new HashMap<>();
	}
	
	
	
	/**
	 * This method should read an edge list and create a graph object from it.
	 * 
	 * Note that, since we cannot define any id's for the nodes, the nodes are
	 * indexed by the natural numbers including zero.
	 * 
	 * setEdgeList can only be called on an empty graph object
	 * @param list
	 * @throws UnsupportedOperationException if the graph object already has nodes or edges
	 */
	public void createFromEdgeList(ArrayList<Integer> list) throws UnsupportedOperationException{
		if (adjacencyList.isEmpty()){
			int numEdges = list.get(1);
			int start = 0;
			int end = 0;
		
			for(int i = 2; i < (numEdges*2)+2; i = i+2){
				start = list.get(i);
				end = list.get(i+1);
				addEdge(start, end, 0);
			}
		}else{
			throw new UnsupportedOperationException();
		}
	}
	
	/**
	 * This method shall convert the graph object into an edge list.
	 * 
	 * Since the graph object allows for arbitrary node ids, nodes, that are not adjacent to another node, cannot be
	 * represented by its id.
	 * @return
	 */
	public ArrayList<Integer> toEdgeList(){
		// Adjazenz zu Kanten
		ArrayList<Integer> edgeList = new ArrayList<Integer>();
		edgeList.add(numberOfNodes()); 
		edgeList.add(numberOfEdges());
		/* Assuming nodes are nicely numbered */
		// Iterate over all Nodes
		for (int i = 0; i < numberOfEdges()+1; i++) {
			ArrayList<IEdge<E>> edges = adjacencyList.get(i);
			// For each Node insert all the edges as (start, end) tuple.
			if (edges != null) {
				edges.forEach( edge -> {
					edgeList.add(edge.getSource());
					edgeList.add(edge.getDestination());
				});					
			}
		}
		return edgeList;
	}
	
	
	/**
	 * This method should read a node list and create a graph object from it.
	 * 
	 * Note that, since we cannot define any id's for the nodes, the nodes are
	 * indexed by the natural numbers including zero.
	 * 
	 * setNodeList can only be called on an empty graph object
	 * @param list
	 * @throws UnsupportedOperationException if the graph object already has nodes or edges
	 */
	public void createFromNodeList(ArrayList<Integer> list) throws UnsupportedOperationException{
		if(!adjacencyList.isEmpty()){
			throw new UnsupportedOperationException(); 
		} else { 
			int i = 2; 
			Integer currentNode = 0; 
			while(i < list.size()){
				Integer valueCurrentNode = list.get(i);
				ArrayList<IEdge<E>> edgeList = new ArrayList<IEdge<E>>(); 
				for(int j = i + 1; j < i + valueCurrentNode + 1; j++){
					edgeList.add(addEdge(currentNode, list.get(j), 0));
				} 
				adjacencyList.put(currentNode, edgeList); 
				currentNode++; 
				i = i + valueCurrentNode + 1; 
				
			}
		} 

		
	}
	
	
	/**
	 * This method shall convert the graph object into a node list.
	 * 
	 * Since the graph object allows for arbitrary node ids, nodes, that are not adjacent to another node, cannot be
	 * represented by its id.
	 * @return
	 */
	public ArrayList<Integer> toNodeList(){
		// Adjazenz zu Knoten
		ArrayList<Integer> nodeList = new ArrayList<Integer>();
		nodeList.add(numberOfNodes());
		nodeList.add(numberOfEdges());
		/* Assuming nodes are nicely numbered
		 * Insert amount of connections, then the destination of the edges.
		 */
		for (int i = 0; i < this.numNodes+1; i++) {
			ArrayList<IEdge<E>> edges = adjacencyList.get(i);
			nodeList.add(edges.size()); // Store amount of connected nodes
			edges.forEach( edge -> nodeList.add(edge.getDestination()));	 // Store destinations
		}
	
		return nodeList;
		
	}
	
	@Override
	public int numberOfNodes() {
		return this.numNodes;
	}

	@Override
	public int numberOfEdges() {
		return this.numEdges;
	}
	
	/**
	 * Adds a new node with the specified meta data to this graph.
	 * @param nodeMetaData	meta data of the added node
	 * @return the new node's index
	 */
	public int addNode(int nodeID ,N nodeMetaData){
		this.adjacencyList.put(nodeID, new ArrayList<>(1));
		return this.numNodes++;
	}
	
	/**
	 * Adds a new edge from node index <tt>src</tt> to node index <tt>dst</tt>.
	 * @param src index of the source node
	 * @param dst index of the destination node
	 * @param weight weight of the edge
	 * @return the created edge object.
	 */
	public Edge<E> addEdge(int src, int dst, double weight){
		Edge<E> toAdd = new Edge<>(src, dst, weight);
		this.addEdge(toAdd);
		return toAdd;
	}

	/**
	 * Adds the specified edge to this graph.
	 * @param edge	the edge that should be added
	 */
	public void addEdge(IEdge<E> edge) {
		int source = edge.getSource();
		ArrayList<IEdge<E>> edges = this.adjacencyList.get(source);
		if (edges == null) { // Auto add Node if not present
			this.addNode(source, null);
			edges = this.adjacencyList.get(source);
		}
		if (adjacencyList.get(edge.getDestination()) == null) {
			this.addNode(edge.getDestination(), null);
		}
		edges.add(edge);
		this.numEdges++;
	}
	
	@Override
	public Iterator<IEdge<E>> edgeIterator() {
		ArrayList<IEdge<E>> edgeList = new ArrayList<IEdge<E>>(numEdges);
		for (int i = 0; i < this.numNodes; i++) {
			edgeList.addAll(this.adjacencyList.get(i));
		}
		return edgeList.iterator();
	}

	@Override
	public Iterator<IEdge<E>> outgoingEdges(int src) {
		return this.adjacencyList.get(src).iterator();
	}

}
