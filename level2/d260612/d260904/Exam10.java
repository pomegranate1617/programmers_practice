package level2.d260904;

public class Exam10 {//피보나치 수
	public static void main(String[] args) {
		System.out.println(solution(3));
		System.out.println(solution(5));
		System.out.println(solution(50));
//		System.out.println(solution(100000));// n이 100000이면 오버플로우 됨...
	}
	
	public static int solution(int n) {
		//2이상의 n을 f(n)에 넣었을 때 1234567로 나눴을 때 나머지 리턴
		//f(n)  = f(n - 1) + f(n - 2) , n은 1이상
		//누적 합 저장
		
		long[] culmulativeNum = new long[n + 1];
		culmulativeNum[0] = 0;
		culmulativeNum[1] = 1;
		
		for(int i = 2; i <= n; i++) {
			culmulativeNum[i] = culmulativeNum[i - 1] + culmulativeNum[i - 2];
			System.out.println("저장된 수 :" + culmulativeNum[i]);
		}
		
		return (int)(culmulativeNum[n] % 1234567);
	}

}
