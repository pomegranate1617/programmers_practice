package level2.d260909;

import java.util.HashMap;
import java.util.Map;

public class Exam12Re {//귤고르기
	public static void main(String[] args) {
		
		int k1 = 6;
		int[] tangerine1 = {1,3,2,5,4,5,2,3};
		System.out.println(solution(k1, tangerine1));
		System.out.println("-----------------------");
		
		int k2 = 4;
		int[] tangerine2 = {1,3,2,5,4,5,2,3};
		System.out.println(solution(k2, tangerine2));
		System.out.println("-----------------------");
		
		int k3 = 2;
		int[] tangerine3 = {1,1,1,1,1,2,2,2,3};
		System.out.println(solution(k3, tangerine3));
		System.out.println("-----------------------");
		
		int k4 = 3;
		int[] tangerine4 = {3, 3, 3, 1, 2};
		System.out.println(solution(k4, tangerine4));
		System.out.println("---------------------------");
		
		int k5 = 3;
		int[] tangerine5 = {3, 1, 3, 1, 2};
		System.out.println(solution(k5, tangerine5));
	}
	
	public static int solution(int k, int[] tangerine) {
		//각 사이즈별로 갯수를 확인하고
		//제일 많은 것들부터 넣을 수 있게
		
		//아예 배열을 정렬하고 시작할까? > 정렬해도 가장 많은 갯수의 사이즈는 알 수 없음...
		Map<Integer, Integer> sizeMap = new HashMap<>();
		
		for(int i = 0; i < tangerine.length; i++) {
			int tangerSize = tangerine[i];
			
			//챗 gpt: 이 if- else 부분은 enhanced for문을 이용해 
			//coutMap.put(size,countMap.getOrDefault(size,0) + 1);
			//한 줄로 만들 수 있음..
			//getOrDefault(key, default)함수  : 맵에 해당 key가 없으면 default반환
			if(sizeMap.containsKey(tangerSize)) {
				int tangerCnt = sizeMap.get(tangerSize);
				sizeMap.replace(tangerSize, ++tangerCnt);
			}else {
				sizeMap.put(tangerSize, 1);
			}
		}
		//굳이 mapToInt를 사용해 Integer를 int형식으로 바꿀 필요 없음.
		//정렬도 sort(Comparator.reverseOrder())사용하면 깔끔함...
		int[] sizeCntArr = sizeMap.values().stream().sorted((cnt1, cnt2) -> {
			if(cnt1 > cnt2) return -1;
			else if(cnt1 == cnt2) return 0;
			else return 1;
		}).mapToInt(cnt -> cnt.intValue()).toArray();
		
		int nowCnt = 0;
		int typeCnt = 0;
		
		for(int i = 0; i < sizeCntArr.length; i++) {
			nowCnt += sizeCntArr[i];
			if(nowCnt >= k) {
				typeCnt = i + 1;
				break;
			}
		}
		
		return typeCnt;
	}

}
