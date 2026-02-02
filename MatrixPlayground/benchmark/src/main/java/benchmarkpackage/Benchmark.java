package benchmarkpackage;
/** The normal Benchmark
 *
 * @author Mark Reissenberger, Daniel Sperber, Lisa Herrmann
 * @version 1.1
 */
public class Benchmark {
	
	/*@
	 @ requires isInitialized;
	 @ requires con.getProcessingunit().getMax_performance(); > 0;
	 @ requires con.getSoftwarelist().get(0).getRechenverbrauch() > 0;
	 @ ensures perf1, perf2, perf3 > 0;
	 @*/
	/**
	 * Performing our benchmark the proper way
	 * @param con The Console we want to get the benchmark for
	 * @param ben The Benchmark object 
	 * @throws ArithmeticException for con.getProcessingunit().getMax_performance(); == 0
	 */
	protected static void performBenchmark(final Console con, final Benchmark ben) {
	
		
		double perf1 = 	1-(con.getSoftwarelist().get(0).getRechenverbrauch()/con.getProcessingunit().getMax_performance());
		
		double perf2 = 	1-(con.getSoftwarelist().get(1).getRechenverbrauch()/con.getProcessingunit().getMax_performance());
		
		double perf3 = 	1-(con.getSoftwarelist().get(2).getRechenverbrauch()/con.getProcessingunit().getMax_performance());
		
		
		System.out.println("the performance of the console " + con.getName() + " is " + (perf1) + " when running the first software");
		System.out.println("the performance of the console " + con.getName() + " is " + (perf2) + " when running the first software");
		System.out.println("the performance of the console " + con.getName() + " is " + (perf3) + " when running the first software");


		
	}

}
