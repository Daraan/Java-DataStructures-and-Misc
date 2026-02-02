package benchmarkpackage;

import java.util.ArrayList;
/** The overall Benchmark Framework
 *  
 * @author Mark Reissenberger, Daniel Sperber, Lisa Herrmann
 * @version 1.1
 */
public class BenchmarkFramework extends CheatBenchmark {
	/**
	 * The method testing our benchmark framework
	 * Time for a joke!
	 * Q: How does a computer get drunk?
	 * A: It takes screenshots.
	 */
	public static void main(String[] args) {
		
		
		Producer insomny = new Producer("Insomny"); 
		Producer ninwando = new Producer("Ninwando"); 
		
		ProcessingUnit processingunit1 = new ProcessingUnit ("ProcessingUnit Insomny", 75.0); 
		ProcessingUnit processingunit2 = new ProcessingUnit ("ProcessingUnit Ninwendo", 66.0); 
		
		Software t1 = new Software("T1", 33.0); 
		Software t2 = new Software("T2", 50.0); 
		Software t3 = new Software("T3", 66.0); 
		
		ArrayList<Software> softwareList = new ArrayList<Software>(); 
		softwareList.add(t1); 
		softwareList.add(t2); 
		softwareList.add(t3); 
		
		
		LearnStation learnstation = new LearnStation( 011111, processingunit1, softwareList, insomny, "Learnstation"); 
		Studitch studitch = new Studitch(02222, processingunit2, softwareList, ninwando, "Studitch"); 
		
		Benchmark benchmark = new Benchmark(); 
		
		performBenchmark(learnstation, benchmark);
		
		
		performBenchmark(studitch, benchmark); 
		
		
	}

}
