package leve1.d260709;

import java.util.HashMap;
import java.util.Map;

public class Exam68Re2 {//가장 많이 받은 선물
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
		//비교 우선 순위 : 준 선물의 개수 > 선물지수 =>둘다 같으면 다음달 선물 x
		
		//출력 : 가장 선물을 많이 받을 사람의 선물개수
		//필요
		//1.각 사람의 전체 보낸선물,받은 선물 개수 =>선물지수
		//2.1:1로 받고 보낸 선물 개수
		Map<String, Map<String,Integer>> giveNTakeMap = new HashMap<>();
		Map<String,Integer> giftScoreMap = new HashMap<>();
		Map<String , Integer> takerMap = new HashMap<>();
		//Integer : 1:1로 주고 받은 선물의 차 
		//(ex)a,b => a가 b에게 준 선물 - b가 a에게 준 선물)
		//키:각 사람,키: 각사람(키)과 주고받은 선물 계산(준선물 - 받은선물) 
		//선물 지수 : 각 사람과 주고 받은 선물양 계산들의 합
		
		for(int i = 0; i < friends.length; i++) {
			takerMap.put(friends[i], 0);
		}
		
		for(int i = 0; i < friends.length; i++) {
			giftScoreMap.put(friends[i], 0);
			giveNTakeMap.put(friends[i], takerMap);
		}
		
		for(int i = 0; i < gifts.length; i++) {
			String[] giveNTakeArr = gifts[i].split(" ");
			String giver = giveNTakeArr[0];
			String taker = giveNTakeArr[1];
			
//			int giveCnt = giveMap.get(giver).get(taker)[];
//			giveMap.replace(giver, ta)
			
			//선물을 준 사람의 (준 선물 - 받은 선물) 증가
			int giveCnt = giveNTakeMap.get(giver).get(taker) + 1;
			giveNTakeMap.get(giver).replace(taker, giveCnt);
			//선물을 받은 사람쪽의 (준 선물 - 받은 선물) 감소
			int takeCnt = giveNTakeMap.get(taker).get(giver) - 1;
			giveNTakeMap.get(taker).replace(giver, takeCnt);
			//각 사람의 선물지수 변화
			giftScoreMap.put(giver,giftScoreMap.get(giver) + 1);
			giftScoreMap.put(taker, giftScoreMap.get(taker) - 1);
		}
		
		int max = -1;
		
		for(int i = 0; i < friends.length; i++) {
			
			String person1 = friends[i];
			
			for(int j = i + 1; j < friends.length; j++) {
				
				String person2 = friends[j];
				int nextMonthGift = 0;
				
				boolean isContainName = giveNTakeMap.get(person1).containsKey(person2);
				int giveMinusTake = giveNTakeMap.get(person1).get(person2);
				
				if(isContainName) {

					if(giveMinusTake > 0) {
						nextMonthGift++;
					}
				}else if(!isContainName || giveMinusTake == 0){
					
					if(giftScoreMap.get(person1) > giftScoreMap.get(person2)) {
						nextMonthGift++;
					}
				}
				if(max < nextMonthGift) max = nextMonthGift;
			}
		}
		return max;
	}

}
