import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef {
	public static void main(String[] args) throws java.lang.Exception {
		// your code goes here
		int T, A, B, D = 0, K = 0, M = 0;
		int k;
		Scanner obj = new Scanner(System.in);
		T = obj.nextInt();

		for (int i = 0; i < T; i++) {
			A = obj.nextInt();
			B = obj.nextInt();
			M = 0;
			while (A != B) {
				if (A > B) {
					K = (A + 1 / 2);

					A = (A + 1 / 2);

				} else if (B > A) {
					K = (B + 1 / 2);
					B = (B + 1 / 2);

				}
				if (A == B) {
					break;
				}

				M = M + K;
			}
			System.out.println(M);
		}

	}
}
