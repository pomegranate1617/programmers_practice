package level2.d260917;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class Exam16Re2 {//N개의 최소공배수
	public static void main(String[] args) {
		int[] arr3 = {2, 8, 11, 40, 100, 13, 17, 23, 25, 50, 32, 43, 21, 11, 15};
		System.out.println(solution(arr3));
		System.out.println("----------------------------");
		
		int[] arr1 = {2, 6, 8, 14};
		System.out.println(solution(arr1));
		System.out.println("----------------------------");
		
		int[] arr2 = {1, 2, 3};
		System.out.println(solution(arr2));
		System.out.println("----------------------------");
		
		int[] arr4 = {2};
		System.out.println(solution(arr4));
		System.out.println("----------------------------");
	}
	
	public static int solution(int[] arr) {

		//소인수분해
		//겹치는 소인수의 경우 밑이 같으면 지수가 큰 쪽을 곱함
		//겹치지 않는 소인수의 경우도 모두 곱합
		
		//arr길이가 1인경우
		if(arr.length == 1) return arr[0];
		//소인수 찾기
		Arrays.sort(arr);
		int max = arr[arr.length - 1];
		Map<Integer, Integer> primeMap = new HashMap<>();//인자 : 소인수,가장 큰 지수의 쌍
		
		//소인수 찾기
		for(int i = 2; i <= max; i++) {
			
			int j;
			for(j = 2; j < i; j++) {
				if(i % j == 0) break;
			}
			
			if(j == i) {
				primeMap.put(i, 0);
			}
		}
		
		//arr의 각 원소 소인수 분해\
		for(int i = 0; i < arr.length; i++) {
			int num = arr[i];
			int[] exponent = new int[num + 1];//지수 저장
			
			//num이 소인수가 될 때까지 나눈다....
			while(primeMap.containsKey(num)) {
				
				Set<Map.Entry<Integer, Integer>> primeMapSet = primeMap.entrySet();
				Iterator<Map.Entry<Integer, Integer>> primeIter = primeMapSet.iterator();
				
				while(primeIter.hasNext()) {
					
					Map.Entry<Integer, Integer> primeEntry = primeIter.next();
					int prime = primeEntry.getKey();
					int primeExponent = primeEntry.getValue();
					
					if(num % prime == 0) {
						num /= prime;
						int exponentNum = ++exponent[prime];
						
						if(exponentNum > primeExponent) {
							primeMap.replace(prime, exponentNum);
						}
						break;
					}
				}
			}
		}
		
		Set<Map.Entry<Integer, Integer>> primeMapSet = primeMap.entrySet();
		Iterator<Map.Entry<Integer, Integer>> primeIter = primeMapSet.iterator();
		
		int lcm = 1;
		while(primeIter.hasNext()) {
			
			Map.Entry<Integer, Integer> primeEntry = primeIter.next();
			int prime = primeEntry.getKey();
			int primeExponent = primeEntry.getValue();
			
			int cnt = 0;
			
			while(cnt < primeExponent) {
				lcm *= prime;
				cnt++;
			}
		}
		
		return lcm;
		
		
		//방법2 모든 원소를 소인수들로 나눈다...단 나눠지지 않으면 자기자신그대로 남고 나뉘면 몫으로 값을 변경
		//모두 소인수가 될 때까지 반복
		
		//이미 소인수인 수들은 따로 빼두고 소인수가 아닌 수들끼리 소인수들로 나눠봄...
		//모두 소인수가 될때까지 반복 => 중간에 소인수가 되면 소인수인 수들의 리스트에 추가하고 계산하지 않음..
		//소인수인 수들의 리스트가 arr의 길이 - 1 만큼이 되면 종료(최종 남는것중 둘 중 하나만 소인수_
		
		//모든 소인수와 몫..나머지?들을 곱한다.
	}
}
