package level2.d260831;

import java.util.Arrays;

public class Exam5 {//최솟값 만들기
	public static void main(String[] args) {
		int[] a1 = {1, 4, 2};
		int[] b1 = {5, 4, 4};
		System.out.println(solution(a1, b1));
		System.out.println("--------------------------");
		
		int[] a2 = {1, 2};
		int[] b2 = {3, 4};
		System.out.println(solution(a2, b2));
	}
	public static int solution(int[] A, int[] B) {
		//작은수 * 큰수 끼리 곱하기
		Arrays.sort(A);
		Arrays.sort(B);
		
		int sum = 0;
		int bIdx = B.length - 1;
		
		for(int i = 0; i < A.length; i++) {
			sum += (A[i] * B[bIdx - i]);
		}
		
		return sum;
	}
}
