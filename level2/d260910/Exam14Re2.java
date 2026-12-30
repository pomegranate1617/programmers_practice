package level2.d260910;

public class Exam14Re2 {//멀리 뛰기
	public static void main(String[] args) {
		
	}
	
	public static int solution(int n) {
		//재귀, 백트래킹 필요해 보임...
		
		//순서
		//1번)1,2중 하나를 골라서 진행
		//2번) n에서 고른 수 만큼 감소시킴
		//감소시킨 수에서 다시 1,2 중 하나를 골라서 진행
		//n이 0이 될때까지 1번,2번 반복(n이 0보다 작아서는 안됨)
		
		int[] jumpTypeArr = {1, 2};
		int cnt = 0;
		
		for(int i = 0; i < jumpTypeArr.length; i++) {
			
			if(n == 0) {
				cnt++;
			}else{
				if(n - jumpTypeArr[i] >= 0) {
					n -= jumpTypeArr[i];
					solution(n);
					n += jumpTypeArr[i];
				}
			}
		}
		
		return cnt % 1234567;
	}

}
