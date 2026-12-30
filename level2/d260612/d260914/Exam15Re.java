package level2.d260914;

public class Exam15Re {//점프와 순간 이동
	public static void main(String[] args) {
		
		System.out.println(solution(5));
		System.out.println(solution(6));
		System.out.println(solution(5000));
		System.out.println(solution(1000000000));
	}
	
	public static int solution(int N) {
		//순간이동 = 배터리 사용x,현재까지 온 거리 * 2의 위치좌표에 이동(이동거리x,좌표o)
		//점프 = 이동 거리만큼 배터리 사용
		//최소 건전지 사용량 리턴
		//가는 거리는 딱 떨어지게 나와야 함.
		
		//n을 0이 될때까지 2(순간이동)로 나누었을 때 각 단계에서 나머지들의 합이 닳은 배터리의 양과 같음
		int battery = 0;
		
		while(N > 0) {
			battery += N % 2;
			N /= 2;
		}
		
		return battery;
	}
	//다른 사람 풀이 : Integer.bitCout(N)해서 N을 이진수로 바꿨을 때 1이 몇개 있는지 바로 구함
}
