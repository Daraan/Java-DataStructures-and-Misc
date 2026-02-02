import java.util.List;

public class main {

	public static String arrToStr(int[] arr) {
		String s = "";
		for (int i=0; i < arr.length; i++) {
			s += arr[i]; 
			if (i < arr.length - 1)
				s += ", ";
		};
		return s;
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BMSearch bm = new BMSearch();
		String word = "jkkookj";
		ss S = bm.initShift(word);
		System.out.println("Last " + arrToStr(bm.initLast(word)));
		System.out.println("Suffix " + arrToStr(S.suffix));
		System.out.println("Shift " + arrToStr(S.shift));
	}

}
