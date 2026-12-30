package leve1.d260709;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Exam68Re3 {//가장 많이 받은 선물 //정답은 맞긴한데 다시 풀어야됨...너무 느림n3
	public static void main(String[] args) {
		
		String[] friends1 = {"muzi", "ryan", "frodo", "neo"};
		String[] gifts1 = {"muzi frodo", "muzi frodo", "ryan muzi", "ryan muzi",
							"ryan muzi", "frodo muzi", "frodo ryan", "neo muzi"};
		System.out.println(solution(friends1, gifts1));
		System.out.println("--------------------------------------------");
		
		String[] friends2 = {"joy", "brad", "alessandro", "conan", "david"};
		String[] gifts2 = {"alessandro brad", "alessandro joy", "alessandro conan",
							"david alessandro", "alessandro david"};
		System.out.println(solution(friends2, gifts2));
		System.out.println("-----------------------------------------------");
		
		String[] friends3 = {"a", "b", "c"};
		String[] gifts3 = {"a b", "b a", "c a", "a c", "a c", "c a"};
		System.out.println(solution(friends3 , gifts3));
	}
	public static int solution(String[] friends, String[] gifts) {
		//출력: 다음 달 가장 많은 선물을 받는 사람의 선물 갯수
		//두 사람이 선물교환 -> 더 많은 선물 준 사람이 다음 달에 +1선물얻음
		//두사람끼리 교환기록x, 교환 횟수 동일 -> 선물지수 높은 사람이 다음 달에 +1선물 얻음
		//선물지수도 같을 경우 선물 못 얻음
		//선물지수 = 준 선물 - 받은 선물
		
		//계산에 필요한 데이터
		//1)1:1로 준 선물 - 받은 선물
		//2)선물 지수 = 전체 준 선물 - 전체 받은 선물(1)번의 합)
		//배열정렬해보자....
		
		Arrays.sort(friends);
		Arrays.sort(gifts);
		//인원수 최대 50,gifts길이 최대 2000
		//이차원 배열 사용시 한사람당 매칭되는 짝이 최대49명이므로 배열이 너무 커질거 
		//같아서 map사용
		Map<String,Map<String,Integer>> oneVsOneMap = new HashMap<>();//1대1 점수 기록
		//주는 사람과 받는사람이 각각 모두 동일한 경우들만 (ex)무지 라이언 인 경우들만 모으기)
		//모아서 (준 선물 - 받은 선물) 구하기
		//결과 값이 음수인 경우 선물 x, 0인 경우 선물지수 비교
		for(int i = 0; i < friends.length; i++) {
			
			oneVsOneMap.put(friends[i],new HashMap<>());
			
			for(int j = 0; j < friends.length; j++) {
				
				if(j == i) continue;
				oneVsOneMap.get(friends[i]).put(friends[j], 0);
			}
		}
		
		
		for(int i = 0; i < gifts.length; i++) {
			
			String[] personArr = gifts[i].split(" ");
			String giver = personArr[0];
			String taker = personArr[1];
			
			//준 사람은 1대1 점수 증가
			oneVsOneMap.get(giver).replace(taker,oneVsOneMap.get(giver).get(taker) + 1);
			//받은 사람은 1대1 점수 감소
			oneVsOneMap.get(taker).replace(giver,oneVsOneMap.get(taker).get(giver) - 1);
		}
		
		
		int[] giftCntArr = new int[friends.length];
		
		for(int i = 0; i < friends.length; i++) {
			
			for(int j = 0 ; j < friends.length; j++) {
				
				if(j == i) continue;
				
				int vsScore = oneVsOneMap.get(friends[i]).get(friends[j]);
				
				if(vsScore > 0) {
					giftCntArr[i]++;
				}else if(vsScore == 0){
					
					int giftScoreI = oneVsOneMap.get(friends[i]).entrySet().stream()
													.mapToInt(entry -> entry.getValue())
													.sum();
					
					int giftScoreJ = oneVsOneMap.get(friends[j]).entrySet().stream()
													.mapToInt(entry -> entry.getValue())
													.sum();
					
					if(giftScoreI > giftScoreJ) giftCntArr[i]++;
				}
			}
		}
		
		
		int max = giftCntArr[0];
		
		for(int i = 1; i < giftCntArr.length; i++) {
			if(max < giftCntArr[i]) max = giftCntArr[i];
		}
		
		return max;
		
	}

}
