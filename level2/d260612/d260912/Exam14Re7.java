package level2.d260912;

import java.util.Arrays;

public class Exam14Re7 {//멀리 뛰기
	public static void main(String[] args) {
		
		System.out.println(solution(4));
		System.out.println(solution(3));
		System.out.println(solution(1));
		System.out.println(solution(10));
		System.out.println(solution(20));
		System.out.println("----------------------");
		System.out.println(solution(50));
		System.out.println(solution(100));
		System.out.println(solution(500));
		System.out.println(solution(2000));
	}
	
	public static long solution(int n) {
		//n = 1 =>1가지 , n = 2 => 2가지 ,n = 3 =>3가지
		//n = 4 =>5가지 , n = 5 =>8가지
		//f(1)= 1,f(2) = 2; (단, n > 0) 
		//f(n) = f(n - 1) + f(n - 2);
		long[] remainderArr = new long[n + 1];
		
//		remainderArr[1] = 1l;
//		remainderArr[2] = 2l;//n이 1일때는 배열인덱스가 1까지만 만들어져서 인덱스초과남..
		if(n >= 1)remainderArr[1] = 1l;
		if(n >= 2)remainderArr[2] = 2l;
		
		for(int i = 3; i < remainderArr.length; i++) {
			remainderArr[i] = (remainderArr[i - 1] + remainderArr[i - 2]) % 1234567;
//			System.out.println("저장:" + remainderArr[i]);
		}
//		System.out.println(Arrays.toString(remainderArr));
		return remainderArr[n];
	}

}
