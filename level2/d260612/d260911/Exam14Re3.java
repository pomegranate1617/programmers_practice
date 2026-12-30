package level2.d260911;

public class Exam14Re3 {//멀리 뛰기//오 ㅋㅋㅋㅋㅋㅋ 처음보는 이상한 에러뜸ㅋㅋㅋㅋㅋㅋㅋㅋㅋㅋㅋㅋ신기ㅋㅋㅋㅋㅋㅋjvm을 당황시킨 코드v^0^v
	// java.lang.instrument ASSERTION FAILED ***: "!errorOutstanding" with message transform method call 
	//failed at s\open\src\java.instrument\share\native\libinstrument\JPLISAgent.c line: 873

	public static void main(String[] args) {
		System.out.println(solution(4));
		System.out.println(solution(3));
	}
	
	public static long solution(int n) {//멀리 뛰기
		 int[] jumpTypeArr = {1, 2};
		 long cnt = 0;
		 
		 for(int i = 0; i < jumpTypeArr.length; i++) {
			 int minusNum = n - jumpTypeArr[i];
			 System.out.println("현재 이동한 거리 : " + jumpTypeArr[i]);
			 if(n - jumpTypeArr[i] <= 0) {
				 if(minusNum == 0) {
					 System.out.println("현재 조합 가능");
					 return ++cnt;
				 }else {
					 System.out.println("현재 조합 불가능");
//					 n += jumpTypeArr[i];
//					 continue;
					 return 0l;
				 }
			 }else {
				 System.out.println("진행 가능");
				 solution(minusNum);
				 System.out.println("새 경우의 수 탐색");
				 solution(minusNum + jumpTypeArr[i]);
//				 return cnt += solution(minusNum);
//				 if(n - jumpTypeArr[i] > 0) {
//					 return solution(n - jumpTypeArr[i]);
//				 }else {
//					 return solution(n);
//				 }
			 }
		 }
		 
		 return cnt % 1234567;
	}

}
