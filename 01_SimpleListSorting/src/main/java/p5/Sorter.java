package de.unistuttgart.dsass2022.ex01.p5;

public class Sorter {

	/**
	 * Performs selection sort on provided list, works directly on list object,
	 * hence no return value
	 * 
	 * @param <T>  The type of list element
	 * @param list List to apply the sorting to; unsorted list at first, sorted list
	 *             in the end
	 */
	public static <T extends Comparable<T>> void selectionSort(ISimpleList<T> list) {
		int n = list.getSize(); 
		int p = n-1; 
		int minIndex = 0; 
		while (p > 0) {
			for (int i = minIndex; i < n; i++) {
				int compareNumber = list.getElement(minIndex).compareTo(list.getElement(i)); 
				if (compareNumber < 0) { // swap if smaller
					list.swapElements(minIndex, i);
					//System.out.print("Swapping " + list.getElement(minIndex) + " and " + list.getElement(i));
				}
			}
			minIndex++;
			p = p-1; 	
		}
	}

	/**
	 * Performs insertion sort on provided list, works directly on list object,
	 * hence no return value
	 * 
	 * @param <T>  The type of list element
	 * @param list List to apply the sorting to; unsorted list at first, sorted list
	 *             in the end
	 */
	public static <T extends Comparable<T>> void insertionSort(ISimpleList<T> list) {
		int n = list.getSize(); 
		for(int i = 1; i < n; i++) {
			T m = list.getElement(i);
			//System.out.println("m is " + m);
			int mposition = i;
			int j = i;
			while (j > 0) {
				if (list.getElement(j-1).compareTo(m) < 0) {
					list.swapElements(j-1, j);
					mposition = j-1;    // Need to keep track where m is going
					j--;
				} else {
					break;
				}
			}
			list.swapElements(mposition, j); // list[j] = m; (╯°□°）╯︵ ┻━┻
		}
	}

	/**
	 * Performs bubble sort on provided list, works directly on list object, hence
	 * no return value
	 * 
	 * @param <T>  The type of list element
	 * @param list List to apply the sorting to; unsorted list at first, sorted list
	 *             in the end
	 */
	public static <T extends Comparable<T>> void bubbleSort(ISimpleList<T> list) {
		int n = list.getSize(); 
		boolean stop; 
		do { 
			stop = true; 	// Try to stop if not canceled by a swap
			for(int i = 0; i < n-1; i++){
				// list[i] < list[i+1]
				// compareTo -> 1 wenn a > b
				// compareTo -> -1 wenn a < b
				// compareTo -> 0 wenn a == b
				if( list.getElement(i).compareTo(list.getElement(i+1)) < 0 ) {
					list.swapElements(i, i+1);
					stop = false; 				// Do one more run
				}
			}
		} while (!stop);
	}
}
