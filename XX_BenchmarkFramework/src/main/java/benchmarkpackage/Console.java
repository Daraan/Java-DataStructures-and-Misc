package benchmarkpackage;

import java.util.ArrayList;
/** The class for all consoles
 *
 * @author Mark Reissenberger, Daniel Sperber, Lisa Herrmann
 * @version 1.1
 */
public abstract class Console {

	final int versionnumber; 
	final ProcessingUnit processingunit;  
	final Producer producer;  
	final ArrayList<Software> softwarelist;  
	final String name; 
	
	
	public Console(final int versionnumber, final ProcessingUnit processingunit, final ArrayList softwarelist, final Producer producer, final String name) {
	this.versionnumber = versionnumber; 
	this.processingunit = processingunit; 
	this.softwarelist = softwarelist; 
	this.producer = producer; 
	this.name = name; 
	}
	
	//Do not click this link ;)
	//https://www.youtube.com/watch?v=dQw4w9WgXcQ
	
	public int getVersionnumber() {
			return versionnumber;
	}
	
	public ProcessingUnit getProcessingunit() {
			return processingunit;
	}
	
	public Producer getProducer() {
			return producer;
	}
	
	public ArrayList<Software> getSoftwarelist() {
			return softwarelist;
	}
	public String getName() {
		return name;
	}
	
}
