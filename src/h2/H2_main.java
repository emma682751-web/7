package h2;

import java.util.Arrays;

public class H2_main {
	public static void main(String[] args) {
	int[] e, f = {2, 7, 1, 9}, g = {5, 6, 7};
	
	e = change(f, g, 3, 2);
	
	for(int i = 0; i < e.length; i++) {
			System.out.print(e[i] + " ");
	}
	}
	
	public static int[] change(int[] a, int[] b, int start, int end) {
	int[] m;
	
	if (end > start) {
		if (Arrays.compare(a, b) != 0) {
			m = Arrays.copyOfRange(a, 0, a.length);
		} else {
			Arrays.sort(a);
			m = Arrays.copyOfRange(a, start, end);
		}
	} else {
		m = new int[0];
	}
	return m;
}
}
