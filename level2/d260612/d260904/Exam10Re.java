package level2.d260904;

public class Exam10Re {
	public static void main(String[] args) {//피보나치 수
//		System.out.println(solution(0));
//		System.out.println(solution(1));
//		System.out.println(solution(2));
		System.out.println(solution(3));
//		System.out.println(solution(4));
		System.out.println(solution(5));
//		System.out.println(solution(6));
//		System.out.println(solution(7));
		System.out.println("f30:");
		System.out.println(solution(30));//f(n)이 1234567을 넘기 직전
		System.out.println("f31:");
		System.out.println(solution(31));//f(n)이 처음으로 1234567을 넘은 경우
		System.out.println(solution(50));
		System.out.println(solution(100));
		System.out.println(solution(100000));// n이 100000이면 long이어도 오버플로우 됨...
		
		//n값   0  1  2  3  4  5  6  7   8
		//나머지 0  1  1  2  3  5  8  13  21
		//공차          1  1  2  3  5  5   8
	}
	
	public static int solution(int n) {
		
		//합을 직접 더해서 확인하고 나누는 방법은 오버플로우나므로 나머지의 규칙을 구해야 오버플로 없이 되는듯?
		
		int[] culmulativeNum = new int[4];
		culmulativeNum[0] = 0;
		culmulativeNum[1] = 1;
		culmulativeNum[2] = culmulativeNum[0] + culmulativeNum[1];
		culmulativeNum[3] = culmulativeNum[1] + culmulativeNum[2];
		
		int increaseNum = 2;
		int remainderNum = culmulativeNum[3] % 1234567;
//		System.out.println("초기 증가값 :" + remainderNum);
		
		if(n <= 3) {
			return culmulativeNum[n] % 1234567;
		}else {
			
			while(increaseNum < n - 2) {
				remainderNum += increaseNum;
				//나머지가 1234567를 넘을 경우 처리 필요
				if(remainderNum >= 1234567) remainderNum %= 1234567;
//				System.out.println("갱신 나머지 값 : " +  remainderNum);
				increaseNum++;
			}
			
			return remainderNum;
		}
		
		//2이상의 n을 f(n)에 넣었을 때 1234567로 나눴을 때 나머지 리턴
		//f(n)  = f(n - 1) + f(n - 2) , n은 1이상
		//누적 합 저장
//		
//		long[] culmulativeNum = new long[n + 1];
//		culmulativeNum[0] = 0; //자동으로 업캐스팅 되긴했지만 long타입은 l붙이기...
//		culmulativeNum[1] = 1;
//		
//		for(int i = 2; i <= n; i++) {
//			culmulativeNum[i] = culmulativeNum[i - 1] + culmulativeNum[i - 2];
//			System.out.println("저장된 수 :" + culmulativeNum[i]);
//		}
//		
//		return (int)(culmulativeNum[n] % 1234567);
	}
}
