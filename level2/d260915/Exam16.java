package level2.d260915;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Exam16 {//N개의 최소공배수
	public static void main(String[] args) {
		
		int[] arr1 = {2, 6, 8, 14};
		System.out.println(solution(arr1));
		
		int[] arr2 = {1, 2, 3};
		System.out.println(solution(arr2));
		
		int[] arr3 = {2, 8, 11, 40, 100, 13, 17, 23, 25, 50, 32, 43, 21, 11, 15};
		System.out.println(solution(arr3));
	}
	
	public static int solution(int[] arr) {
		//arr에 담긴 n개의 수들의 최소공배수 리턴
		
		//방법1) 뭔가 비효율적임
//		//소인수분해
//		//겹치는 소인수의 경우 밑이 같으면 지수가 큰 쪽을 곱함
//		//겹치지 않는 소인수의 경우도 모두 곱합
//		
//		Map<Integer, Integer> primeMap = new HashMap<>();//소인수, 지수의 짝
//		
//		//소인수 분리
//		Arrays.sort(arr);
//		int max = arr[arr.length - 1];
//		
//		for(int i = 2; i < max; i++) {
//			int j;
//			for(j = 2; j < i; j++) {
//				if(i % j == 0) break;
//			}
//			if(j == i) primeMap.put(i, 0);
//		}
//		
//		//각 수를 소인수로 나누기
//		for(int i = 0; i < arr.length; i++) {
//			int num = arr[i];
//			
//			while(!primeMap.containsKey(num)){
//				
//			}
//		}
		
		//가장 큰 수의 배수를 구해서 각 원소로 모두 나누어지는지 확인//너무 오래걸림...
		Arrays.sort(arr);
		int max = arr[arr.length -1];
		
		int circuit = 1;
		int LCM;
		
		while(true) {
			boolean isAllPass = true;
			LCM = max * circuit;
			System.out.println("최소공배수 :" + LCM);
			
			for(int i = 0; i < arr.length; i++) {
				if(LCM % arr[i] != 0) {
					isAllPass = false;
					break;
				}
			}
			
			circuit++;
			System.out.println("증가");
			if(isAllPass == true) break;
		}
		
		return LCM;
	}

}
