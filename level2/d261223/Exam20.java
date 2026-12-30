package level2.d261223;

import java.util.Arrays;

public class Exam20 {//주식가격
	public static void main(String[] args) {
		
		System.out.println(Arrays.toString(solution(new int[] {1,2,3,2,3})));
		System.out.println(Arrays.toString(solution(new int[] {5,4,3,2,1})));
		System.out.println(Arrays.toString(solution(new int[] {5,4,4,4,2,1})));
	}
	public static int[] solution(int[] prices) {
		
		int[] answer = new int[prices.length];
		answer[0] = prices.length- 1;
		
		for(int i = 1; i < prices.length; i++) {
			//이전 원소에 비하여 가격이 떨어졌는지 체크
			int prev = prices[i - 1];
			//가격떨어지면 남은원소 - 1
			//남은 원소 = prices길이 - 현재 인덱스 - 1
			int time = prices.length - i - 1;
			
			if(prev > prices[i]) answer[i] = time - 1;
			else answer[i] = time;
		}
		
		return answer;
	}

}
