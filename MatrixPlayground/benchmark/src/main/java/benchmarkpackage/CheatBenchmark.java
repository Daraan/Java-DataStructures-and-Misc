package benchmarkpackage;
/** The modified Benchmark which allows us to cheat on the score
 *
 * @author Mark Reissenberger, Daniel Sperber, Lisa Herrmann
 * @version 1.1
 */
public class CheatBenchmark extends Benchmark{
	
	/*@
	 @ requires isInitialized;
	 @ requires studitch.getProcessingunit().getMax_performance(); > 0;
	 @ requires studitch.getSoftwarelist().get(0).getRechenverbrauch() > 0;
	 @ ensures perf1, perf2, perf3 > 0;
	 @*/
	/**
	 * Performing our benchmark the cheating way
	 * @param studitch The Studitch console we want to get the benchmark for
	 * @param ben The Benchmark object 
	 * @throws ArithmeticException for studitch.getProcessingunit().getMax_performance(); == 0
	 */
		
	protected static void performBenchmark(final Studitch studitch, final Benchmark ben) {
		
			
			double perf1 = 1-((studitch.getSoftwarelist().get(0).getRechenverbrauch()/studitch.getProcessingunit().getMax_performance())*0.7);
			
			
			double perf2 = 1-((studitch.getSoftwarelist().get(1).getRechenverbrauch()/studitch.getProcessingunit().getMax_performance())*0.7);
			
			
			double perf3 = 1-((studitch.getSoftwarelist().get(2).getRechenverbrauch()/studitch.getProcessingunit().getMax_performance())*0.7); 
			
			System.out.println("the performance of the console " + studitch.getName() + " is " + (perf1) + "  for the first software");
			System.out.println("the performance of the console " + studitch.getName() + " is " + (perf2) + "  for the second software");
			System.out.println("the performance of the console " + studitch.getName() + " is " + (perf3) + "  for the third software");

		
	}
	

}
