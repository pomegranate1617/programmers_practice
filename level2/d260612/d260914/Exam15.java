package level2.d260914;

public class Exam15 {//점프와 순간 이동
	public static void main(String[] args) {
		System.out.println(solution(5));
		System.out.println(solution(6));
		System.out.println(solution(5000));
		System.out.println(solution(1000000000));
	}
	
	public static int solution(int N) {
		//순간이동 = 배터리 사용x,현재까지 온 거리 * 2
		//점프 = 이동 거리만큼 배터리 사용
		//최소 건전지 사용량 리턴
		//가는 거리는 딱 떨어지게 나와야 함.
		
		//처음에 점프 사용,두번째부터 순간이동만 사용
		//,거리 맞추기 위해 순간이동으로 이동거리를 초과하기 직전부터 남은 거리는 점프로 이동
		int nowDistance = 1;
		int battery = 1;
		
		while(nowDistance < N) {
			if(nowDistance * 2 <= N) {
				nowDistance *= 2;
			}else {
				break;
			}
		}
		
		battery += (N - nowDistance);
		
		return battery;
	}
}
