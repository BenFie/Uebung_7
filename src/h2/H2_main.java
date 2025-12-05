package h2;

import java.util.Arrays;

public class H2_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] a = {5, 2, 9, 1};
        int[] b = {3, 9, 8, 1};

        int[] z = change(a, b, 1, 3);

        System.out.println(Arrays.toString(z));

	}

	
	public static int[] change(int[] a, int[] b, int start, int end) {
		
		if(end <= start){
			return new int [0];
		}
		 if (Arrays.compare(a, b) != 0) {
	            
	        return Arrays.copyOf(a, a.length);
	        }
		 int[] sorted = Arrays.copyOf(a, a.length);

	        Arrays.sort(sorted);

	     return Arrays.copyOfRange(sorted, start, end);
	    }
	}

