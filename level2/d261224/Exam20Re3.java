package level2.d261224;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

public class Exam20Re3 {//주식가격
	public static void main(String[] args) {
		System.out.println(Arrays.toString(solution(new int[] {1,2,3,2,3})));
		System.out.println(Arrays.toString(solution(new int[] {5,4,3,2,1})));
		System.out.println(Arrays.toString(solution(new int[] {5,4,4,4,2,1})));
	}
	
	public static int[] solution(int[] prices) {
		
//		Stack<Integer> priceSt = new Stack<>();
//		int[] answerArr = new int[prices.length];
//		int idx = 0;
//		
//		for(int i = 0; i < prices.length; i++) {
//			
//			if(!priceSt.isEmpty() && prices[i] < priceSt.peek()) {
//				answerArr[idx++] = priceSt.size() - 1;
//				priceSt.clear();
//			}else {
//				priceSt.push(prices[i]);
//			}
//		}
		Queue<Integer> priceQue = new ArrayDeque<>();//큐 종류 뭐있었지?;;priorityQueue밖에 기억안남 ㅠㅠ
		int[] answerArr = new int[prices.length];
		int idx = 0;
		
		for(int i = 0; i < prices.length; i++) {
			
			if(!priceQue.isEmpty() && prices[i] < priceQue.peek()) {
				
				int endTime = priceQue.size();
				
//				while(idx < priceQue.size()) {
//					answerArr[idx++] = endTime--;
//				}
				for(int j = idx; j < idx + priceQue.size(); j++) {
					answerArr[idx++] = endTime--;
				}
				
				priceQue.clear();
				priceQue.offer(prices[i]);
				
			}else {
				priceQue.offer(prices[i]);
			}
		}
		
		if(!priceQue.isEmpty()) {
			int remain = priceQue.size();
			for(int i = idx; i < prices.length; i++) {
				answerArr[i] = --remain;
			}
		}
		
		return answerArr;
	}

}
