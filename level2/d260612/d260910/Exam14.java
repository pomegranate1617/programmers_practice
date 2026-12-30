package level2.d260910;

public class Exam14 {//멀리 뛰기
	
//	public final static  int ONE = 1;
//	public final static int TWO = 2;
	
	public static void main(String[] args) {
		System.out.println(solution(4));
		System.out.println(solution(3));
	}
	
	public static int solution(int n) {
		//n까지 도달하기 위해 뛰는 방법의 수  % 1234567 리턴
		//1칸 또는 2칸씩만 뛰기가능
		//뭔가 재귀함수랑 백트래킹 필요한 느낌....나 못하는데;;=>아니었다고 한다..;;
		
		//1칸씩으로 전부 뛰는 경우,2칸씩으로 전부 뛰는 경우 =>2가지
		//1칸,2칸씩 섞어서 뛰는 경우만 구해서 위에거 더하기
		
		//
//		public final static int ONE = 1;//함수 안에서는 상수선언 불가
		int[] jumpTypeArr = {1, 2};
		int cnt = 0;
		
		for(int i = 0; i < jumpTypeArr.length; i++) {
			
			while(n > 0) {
				n -= jumpTypeArr[i];
				solution(n);
				cnt++;
			}
		}
		
		return cnt % 1234567;
	}

}
