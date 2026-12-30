package level2.d261224;

import java.util.Arrays;

public class Exam20Re4 {//주식 가격
	public static void main(String[] args) {
		System.out.println(Arrays.toString(solution(new int[] {1,2,3,2,3})));
		System.out.println(Arrays.toString(solution(new int[] {5,4,3,2,1})));
		System.out.println(Arrays.toString(solution(new int[] {5,4,4,4,2,1})));
		System.out.println(Arrays.toString(solution(new int[] {2,3,2,3,1,2})));
	}
	
	public static int[] solution(int[] prices) {//이중for문으로 말고 스택.큐 사용해서 O(n)으로 풀기
		
		int[] answerArr = new int[prices.length];
		
		for(int i = 0; i <prices.length - 1; i++) {
			
			for(int j = i + 1; j < prices.length; j++) {
				
				if(prices[i] > prices[j]) {
					answerArr[i] = j - i;
					break;
				}else {
					answerArr[i] = prices.length - i - 1;
				}
			}
		}
		
		return answerArr;
	}

}
