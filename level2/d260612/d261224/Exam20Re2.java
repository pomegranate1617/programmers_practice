package level2.d261224;

import java.util.Arrays;

public class Exam20Re2 {//주식가격 //다음값만 확인해서 답 틀리게 나옴
	public static void main(String[] args) {
		System.out.println(Arrays.toString(solution(new int[] {1,2,3,2,3})));
		System.out.println(Arrays.toString(solution(new int[] {5,4,3,2,1})));
		System.out.println(Arrays.toString(solution(new int[] {5,4,4,4,2,1})));
	}
	
	public static int[] solution(int[] prices) {
		//현재 위치에서 처음으로 가격이 떨어지는 때 확인하여 유지초수 계산
		//가격이 떨어지면 떨어진 위치의 인덱스 - 기준위치의 인덱스가 유지시간
		//반환배열의 길이 = prices배열의 길이
		//반환 배열의 각 원소의 초기값 = 뒤에 남은 원수의 갯수
		int[] answer = new int[prices.length];
		int element = prices.length - 1;
		
		for(int i = 0; i < answer.length; i++) {
			answer[i] = element--;
		}
		//O(n)이 나오려면 prices를 뒤에서 부터 읽어야 되나?
		//거꾸로 읽으면서 현재값(i)이 이후 값(i + 1)보다 크면  반환배열 초기값에서 -1
		for(int i = prices.length - 2; i >= 0; i--) {
			if(prices[i] > prices[i + 1]) answer[i]--;
		}
		
		return answer;
	}

}
