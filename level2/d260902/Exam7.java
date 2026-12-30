package level2.d260902;

public class Exam7 {//숫자의 표현
	public static void main(String[] args) {
		System.out.println(solution(15));
		System.out.println(solution(1));
		System.out.println(solution(10000));
	}
	
	public static int solution(int n) {
		//연속한 자연수의 합이 n이 되는 경우의 수
		
		//더하는 자연수는 n을 초과해서는 안된다..
		//더하는 자연수들의 합이 n을 초과하면 멈춘다.
		
		int startNum = 1;
		int caseCnt = 0;
		
		//다른사람풀이 : 주어진 자연수를 연속된 자연수의 합으로 표현하는 방법의 수는 주어진 수의 홀수 약수의 갯수와 같다.
		while(startNum <= n) {
			
			int increaseNum = startNum;
			int sum = 0;
			
			while(sum < n) {
				sum += increaseNum;
				increaseNum++;
			}
			
			if(sum == n) caseCnt++;
			
			startNum++;
		}
		
		return caseCnt;
		
	}

}
