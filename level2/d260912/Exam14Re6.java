package level2.d260912;

import java.math.BigInteger;

public class Exam14Re6 {//멀리 뛰기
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
		//오버플로우인거 같아서 BigInteger로 바꿔봄...
		BigInteger cnt = new BigInteger("0");
		int[] jumpTypeArr = {1, 2};
		
		if(n == 0) {
			return 1;
		}else if(n < 0) {
			return 0;
		}else {
			//타입 문제가 아니라 재귀가 너무 깊어져서 특정 수 이상은 답이 안나오는 거 같음..
			cnt = cnt.add(BigInteger.valueOf(solution(n - jumpTypeArr[0])));
//			System.out.println("현재값:" + cnt);
			cnt = cnt.add(BigInteger.valueOf(solution(n - jumpTypeArr[1])));
			cnt = cnt.remainder(BigInteger.valueOf(1234567));
			String transCnt = String.valueOf(cnt);
			return Long.parseLong(transCnt);
		}
	}

}
