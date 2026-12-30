package level2.d260912;

public class Exam14Re5 {//멀리뛰기
	public static void main(String[] args) {
//		System.out.println(solution(4));
//		System.out.println(solution(3));
//		System.out.println(solution(1));
//		System.out.println(solution(10));
		System.out.println(solution(20));
//		System.out.println(solution(50));//특정 수 이상이면 값이 안나오고 무한반복함..ㅠㅠ
//		System.out.println(solution(100));
//		System.out.println(solution(500));
//		System.out.println(solution(2000));
	}
	
	public static long solution(int n) {
		
		long totalCnt = 0;
		
		int[] jumpTypeArr = {1, 2};
		
		if(n == 0) {
			return 1;
		}else if(n < 0) {
			return 0;
		}else {
			int cnt1 = 0;
			int cnt2 = 0;

			cnt1 += (solution(n - jumpTypeArr[0]) % 1234567);
			cnt2 += (solution(n - jumpTypeArr[1]) % 1234567);
			
			totalCnt += (cnt1 + cnt2) % 1234567;
			
			return totalCnt;
		}
		
		
	}

}
