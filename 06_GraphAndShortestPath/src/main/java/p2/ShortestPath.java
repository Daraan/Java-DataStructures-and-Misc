package de.unistuttgart.dsass2022.ex07.p2;


import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;



public class ShortestPath implements IShortestPath {
	
	private final IWeightedGraph graph;
	private final long startNode;
	private final IEdge edge;
	Queue<Long> unmarkedNodes;
	Map<Long, Double> distances;

	/*
	 * syntactic sugar function to conveniently create shortest path objects from
	 * graphs
	 */
	public static ShortestPath calculateFor(IWeightedGraph g, long startNode) {
		return new ShortestPath(g, startNode);
	}

	/**
	 * Initializes the shortest path for weighted graph <tt>graph</tt> from starting
	 * node <tt>startNode</tt>. Calls the dijkstra(graph, startNode) method to
	 * execute the Dijkstra algorithm.
	 * 
	 * @param graph     the weighted graph
	 * @param startNode the starting node
	 */
	public ShortestPath(IWeightedGraph graph, long startNode) {
		this.graph = graph;
		this.startNode = startNode;
		this.edge = null;
		this.distances = new HashMap<Long,Double>();
		dijkstra(this.graph, this.startNode);
	}
	
	
	private class NodeComperator implements Comparator {
		@Override
		public int compare(Object o1, Object o2) {
			return distances.get(o1).compareTo(distances.get(o2));
		}	
	}
	
	/**
   * Computes the Dijkstra algorithm on the weighted graph <tt>graph</tt>
   * from starting node <tt>startnode</tt>. This method is started after
   * initializing a ShortPath object.
   * 
   * @param graph 		the weighted graph
   * @param startnode 	the starting node
   */
	public void dijkstra(IWeightedGraph graph, long startnode) {
		//Distanzen setzen - Init
		graph.nodeIDIterator().forEachRemaining(
				l -> distances.put(l,  Double.POSITIVE_INFINITY) // All NodeIDs to infinity
		);
		distances.put(startNode, 0.0);

		//Sachen in Queue schmeißen *stopf*stopf*
		unmarkedNodes = new PriorityQueue<Long>(graph.numberOfNodes(), new NodeComperator());
	

		//die eigentliche magie <( ‵□′)>───*
		while(!unmarkedNodes.isEmpty()){
			// take Node with minimal Q from top
			Long minimalNode = unmarkedNodes.poll(); // TODO: Test if Minimum OR maximum!
			// for each v in Successor(u) schnitt Q do w
			/// Therefore get all edges
			Iterator<IEdge> edgesToAllSuccessors = graph.outgoingEdges(graph.getNode(minimalNode).getID()); // All Successors
			/// Then check for all successors if in Q
			Set<IEdge> successorEdges = new HashSet<IEdge>(); // All edges to successors that are still in Q
			edgesToAllSuccessors.forEachRemaining( 
					edge -> {
						// todo iterate over Q, check in set more efficient
						if (unmarkedNodes.contains( edge.getDestination()) ) { // Insert all successors which are in the Q
							successorEdges.add(edge);
						}
					} 
			);
			// For all sucessors that are still in Q
			for(IEdge edge : successorEdges){
				if(distances.get(edge.getSource()) + edge.getWeight() < distances.get(edge.getDestination())){ // edge.getWeight()
					//zu verändertes Element aus queue nehmen, ändern, und wieder rein schmeißen 
					long destination = edge.getDestination();
					//unmarkedNodes.remove(destination); 
					// Add Set for marked nodes?
					distances.replace(destination, distances.get(edge.getSource()) + edge.getWeight()); 
					
					// Queue anpassen oder so 
					// Alles rausnehmen und wieder rein tun.
					/// Zwischenspeichern
					ArrayList<Long> temp = new ArrayList<Long>();
					temp.addAll(unmarkedNodes); 
					unmarkedNodes.clear();
					unmarkedNodes.addAll(temp); // und wieder rein, damit PrioQ sich anpasst
					//unmarkedNodes.add(edge.getDestination()); ////////
					
					//Das ist blöööööööööööööööööööööööööööööööööööööd :( ( *^-^)ρ(*╯^╰)
				}
			}
		
		}		  
	}

	@Override
	public double distanceTo(long destination) {
		// TODO Auto-generated method stub
		Iterable<IEdge> edges = pathTo(destination);
		double distance = 0;
		for (IEdge edge : edges) {
			distance += edge.getWeight();
		}
		return distance;
	}

	  /**
	   * Returns a boolean whether there is a path from the starting node
	   * <tt>startnode</tt> to node <tt>destination</tt>?
	   * 
	   * @param destination 	the destination node
	   * @return <tt>true</tt> if there is a path from the starting node
	   *         <tt>startnode</tt> to node <tt>destination</tt>, and
	   *         <tt>false</tt> otherwise
	   */
	public boolean existsPathTo(long destination) { //hellooooooooooooooooooooooooo
		// Geht natürlich auch gaaanz einfach anders.
		//Tiefensuche vom Startknoten, wenn destination gefunden -> return true, wenn nicht -> return false
		if (distances.get(destination) < Double.POSITIVE_INFINITY) {
			// was visted by Dijsktra....
		}
		Set<Long> visitedNodes = dfs(destination);
		return visitedNodes.contains(destination);
	}
		

	public Set<Long> dfs(long destination){
		//long startNumber; 
		// Get next nodes beside start and start with cheapest.
		/// Get all edges
		Iterator<IEdge> edgesToSuccessors = graph.outgoingEdges(this.startNode);
		/// NodeIDs from edges 
		ArrayList<Long> nextNodes = new ArrayList<Long>();
		edgesToSuccessors.forEachRemaining(edge -> nextNodes.add(edge.getDestination()));
		/// Sort Nodes 
		nextNodes.sort(new NodeComperator()); // Cheapest Node is in front.
		
		ArrayList<IEdge> path = new ArrayList<IEdge>();
		double pathCost = 0;
		Set<Long> visitedNodes = new HashSet<Long>();
		visitedNodes.add(this.startNode);
		
		for (long node : nextNodes) {
			if (visitedNodes.contains(node)) {
				continue;
			}
			visit(node, visitedNodes);
		}
		return visitedNodes;
	}

	//Meine Freindin rief an, ob ich mitkommen kann,
	//Auf die Hütte im Schnee und ich sagte 'Oke'.
	//In der Sonne im März, da verlor ich mein Herz,
	//Als ich ihn damals sah:
	//Er war Student aus Uppsala

	//Ein Student aus Upsalalala, Lalalalala, Lalalalala
	//Ein Student aus Upsalalala, Lalalalalala

	//Und am Abend beim Tee auf der Hütte im Schnee
	//Sprach er leise zu mir: 'Ich bleib immer bei dir!'
	//Und wir hatten kein Geld, aber schön war die Welt,
	//Denn der Himmel war nah
	//Und mein Student aus Uppsala

	//Ein Student aus Upsalalala, Lalalalala, Lalalalala
	//Ein Student aus Upsalalala, Lalalalalala

	//Ich kam später im Mai an der Hütte vorbei
	//Und ich fand keinen Schnee, denn es blüte der Klee
	//Und die Sonne sie schien und ich dachte an ihn,
	//Den ich nie wieder sah
	//Er war Student aus Uppsala
	
	//Ein Student aus Upsalalala, Lalalalala, Lalalalala
	//Ein Student aus Upsalalala, Lalalalalala

	private void visit (long nodeNumber, Set<Long> visitedNodes)  {
		// Get next nodes
		Iterator<IEdge> edgesToSuccessors = graph.outgoingEdges(nodeNumber);
		/// NodeIDs from edges 
		ArrayList<Long> nextNodes = new ArrayList<Long>();
		edgesToSuccessors.forEachRemaining(edge -> nextNodes.add(edge.getDestination()));
		/// Sort Nodes that cheapest comes first
		nextNodes.sort(new NodeComperator()); // Cheapest Node is in front.
	
		visitedNodes.add(nodeNumber);	//Dieser Knoten wird als Besucht angesehenr
		for(Long node : nextNodes){     // for (type name : Iterable)
			if( !visitedNodes.contains(node)) //Wenn bei i ein 
				//Knoten existiert und er noch nicht besucht wurde dann… 
			{            
				visit(node, visitedNodes); 	//rekursiver Methodenaufruf
			} 
		}
	}
	
	//	Es lebte einst ein Bauer vor nicht langer Zeit
	//	Mit seiner Tochter, einer wunderschönen Maid
	//	Hoch im Norden und das kleine Spargelfeld
	//	Das sie besaßen hatten sie schon längst bestellt
	//	Als die Zeit der Ernte dann gekommen war
	//	Half ein Jüngling mit, so hold und wunderbar
	//	Dass die schöne Maid alsbald ihr Herz verlor
	//	Und ihm auf dem Feld, ihre Liebe schwor
	//
	//	[Refrain]
	//	Sie liebte den Spargelstecher von Vögelsen
	//	Der alle Mädchenherzen brach
	//	Weil der Spargelstecher von Vögelsen
	//	Stets so schön charmant den Spargel stach
	
	  /**
	   * Returns the edges of the shortest path from the starting node
	   * <tt>startnode</tt> to node <tt>destination</tt>.
	   * Example: A path exists <tt>s--->u--->x--->y</tt> then the iterable will
	   * begin with the edge from node <tt>s</tt> to node <tt>u</tt>, then the
	   * edge from node <tt>u</tt> to node <tt>x</tt> and then the edge from
	   * node <tt>x</tt> to node <tt>y</tt>.
	   * 
	   * @param destination		the destination node
	   * @return a shortest path from the starting node <tt>startnode</tt> to
	   *         node <tt>destination</tt> as an iterable of the
	   *         edges, and <tt>null</tt> if no such path exists
	   */
	public Iterable<IEdge> pathTo(long destination) {
		IWeightedGraph graph = this.graph;
		ArrayList<IEdge> path = new ArrayList<IEdge>(); // Path the destination. Must be reversed!
		
		INode destNode = graph.getNode(destination);
		INode node = destNode;
		long id = destination;
		
		// Does not work as incoming edges are not known.... ヽ（≧□≦）ノ
		/* Walk backwards from destination 
		 * as we know in Dijstrka the costs will be reduced the closer we get 
		 * to the start.
		 */
		/*
		while (id != startNode) {
			// Check adjactant nodes which one is the cheapest
			Iterator<IEdge> edgesIter = graph.outgoingEdges(node.getID() );
			double minCost = Double.POSITIVE_INFINITY;
			long nextNode;
			IEdge nextEdge;
			
			while (edgesIter.hasNext()) {
				IEdge edge = edgesIter.next();
				// We don't know if source or dest is the current node
				long testNode = id == edge.getSource() ? edge.getDestination() : edge.getSource();
				// Check if Dijkstra distance get's shorter
				if ( distances.get(testNode)  < minCost  ) {
					nextNode = testNode;  // Update data for next
					minCost = distances.get(testNode);
					nextEdge = edge;
				}
			}
			//assert nextNode;
			id = nextNode;
			path.add(nextEdge);
		}
		Collections.reverse(path);
		*/
		return path;
	}

}
