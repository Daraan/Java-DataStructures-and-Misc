package benchmarkpackage;
/** The processing unit of a console
 *
 * @author Mark Reissenberger, Daniel Sperber, Lisa Herrmann
 * @version 1.1
 */
public class ProcessingUnit {
	
	//Boring class, time for a joke!
	//Why are Communists bad Java programmers?
	//They don't like classes.
	
	//Constructor
	final String name; 
	final Double max_performance; 

	public ProcessingUnit(final String name, final Double max_performance) {
		this.name = name; 
		this.max_performance = max_performance; 
	}

	public String getName() {
		return name;
	}

	public Double getMax_performance() {
		return max_performance;
	}
}
