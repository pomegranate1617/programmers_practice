package level2.d260910;

public class Exam14Re {//멀리 뛰기
	
//	public final static  int ONE = 1;
//	public final static int TWO = 2;
	
	public static void main(String[] args) {
		System.out.println(solution(4));
//		System.out.println(solution(3));
	}
	
	public static int solution(int n) {
		//n까지 도달하기 위해 뛰는 방법의 수  % 1234567 리턴
		//1칸 또는 2칸씩만 뛰기가능
		//뭔가 재귀함수랑 백트래킹 필요한 느낌....나 못하는데;;
		
		//1칸씩으로 전부 뛰는 경우,2칸씩으로 전부 뛰는 경우 =>2가지
		//1칸,2칸씩 섞어서 뛰는 경우만 구해서 위에거 더하기
		
		//
//		public final static int ONE = 1;//함수 안에서는 상수선언 불가
		
		//순서
		//1,2중 하나를 골라서 진행
		//n에서 고른 수 만큼 감소시킴
		//감소시킨 수에서 다시 1,2 중 하나를 골라서 진행
		//n이 0이 될때까지 반복(n이 0보다 작아서는 안됨)
		int[] jumpTypeArr = {1, 2};
		int cnt = 0;
		
		//jumpTypeArr[1]부분으로 안넘어감...
		for(int i = 0; i < jumpTypeArr.length; i++) {
			//1-----------------------
			while(n > 0) {
				
				if(n - jumpTypeArr[i] >= 0) {
					System.out.println(n + "에서" + jumpTypeArr[i] + "만큼 뜁니다.");
					n -= jumpTypeArr[i];
					System.out.println("남은 거리 : " + n);
					solution(n);
//					System.out.println("현재 n의 값" + n);
					cnt++;
//					System.out.println();
				}else {
					cnt++;
					break;
				}
			}
			
			//2-------------------
//			while(n > 0) {
//				int selectType = jumpTypeArr[i];
//				System.out.println(n + "에서" + selectType + "만큼 뜁니다.");
//				if(n - selectType >= 0) {
//					n -= selectType;
//					System.out.println("남은 거리 : " + n);
//					solution(n);
//					cnt++;
//				}else {
//					break;
//				}
//			}
			
		}
		
		return cnt % 1234567;
	}

}
