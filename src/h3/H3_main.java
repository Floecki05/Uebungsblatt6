package h3;
import java.util.Arrays;
public class H3_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}
	public static boolean compareArraysVal(int[] a, int[] b) {
        if (a.length != b.length) {
            return false;
        }

        int[] sortedA = a.clone(); 
        int[] sortedB = b.clone();

        Arrays.sort(sortedA);
        Arrays.sort(sortedB);

        for (int i = 0; i < sortedA.length; i++) {
            if (sortedA[i] != sortedB[i]) {
                return false;
            }
        }

        return true;
    }
}
