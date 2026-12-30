package level2.d260912;

public class Exam14Re4 {//멀리뛰기
	public static void main(String[] args) {
//		System.out.println(solution(4));
//		System.out.println(solution(3));
//		System.out.println(solution(1));
//		System.out.println(solution(10));
		System.out.println(solution(2000));//n이 2000인 경우 안나옴 ㅠㅠㅠ왜지?;;
		
	}
	
	public static long solution(int n) {
		//멀리뛰기 방법의 수 % 1234567 리턴
		
		//종료 조건 : n이 0 이하일 경우
		long cnt = 0;
		int[] jumpTypeArr = {1, 2};
		
		if(n == 0) {
			return 1;
		}else if(n < 0) {
			return 0;
		}else {
//			for(int i = 0; i < jumpTypeArr.length; i++) {
//				int jumpType = jumpTypeArr[i];
//				
//			}
			System.out.println("멀리뛰기1");
			cnt += (solution(n - jumpTypeArr[0]) % 1234567);
			System.out.println("멀리뛰기2");
			cnt += (solution(n - jumpTypeArr[1]) % 1234567);
			
			return cnt % 1234567;
		}
	}

}
