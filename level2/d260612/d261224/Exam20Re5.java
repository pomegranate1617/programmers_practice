package level2.d261224;

import java.util.Arrays;
import java.util.Stack;

public class Exam20Re5 {//주식 가격
	public static void main(String[] args) {
		System.out.println(Arrays.toString(solution(new int[] {1,2,3,2,3})));
		System.out.println(Arrays.toString(solution(new int[] {5,4,3,2,1})));
		System.out.println(Arrays.toString(solution(new int[] {5,4,4,4,2,1})));
		System.out.println(Arrays.toString(solution(new int[] {2,3,2,3,1,2})));
		System.out.println(Arrays.toString(solution(new int[] {2,3,1,2,1,2})));
	}
	
	public static int[] solution(int[] prices) {//모르겠어ㅠㅠㅠㅠㅠㅠㅠㅠㅠ
		//큐 사용
		//각 주식가격이 모두 떨어지지 않을 경우로 배열 초기화
		//offer되는 경우는 초기화한 기존 원소 유지
		//poll되는 경우는 이전 인덱스의 원소에서 -1
		int[] answerArr = new int[prices.length];
		int time = prices.length - 1;
		
		for(int i = 0; i < answerArr.length; i++) {
			answerArr[i] = time--;
		}
		
//		Queue<Integer> priceQue = new ArrayDeque<>();
		Stack<Integer> priceSt = new Stack<>();
		
		for(int i = 0; i < prices.length - 1; i++) {
			if(!priceSt.isEmpty() && prices[i] <  priceSt.peek()) {
				answerArr[i] -= (prices.length - i -1);
				priceSt.clear();
				
			}else {
				priceSt.push(prices[i]);
			}
		}
		
		return answerArr;
		
	}

}
