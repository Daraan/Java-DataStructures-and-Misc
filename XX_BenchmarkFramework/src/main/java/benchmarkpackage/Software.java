package benchmarkpackage;
/** Software which runs on consoles 
 *
 * @author Mark Reissenberger, Daniel Sperber, Lisa Herrmann
 * @version 1.1
 */
public class Software {
	
	//Boring class, time for a joke!
	
	//Q: “What's the object-oriented way to become wealthy?”
	//A: Inheritance
	
	//Constructor
		final String title;
		final Double rechenverbrauch;
		
		public Software(final String title, final Double rechenverbrauch) {
			this.title = title;
			this.rechenverbrauch = rechenverbrauch;
		}

		public String getTitle() {
			return title;
		}

		public Double getRechenverbrauch() {
			return rechenverbrauch;
		}
}
