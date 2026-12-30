//package leve1.d260708;
//
//import java.util.HashMap;
//import java.util.Map;
//
//public class Exam68 {//가장 많이 받은 선물
//	public static void main(String[] args) {
//		
//	}
//	public static int solution(String[] friends, String[] gifts) {
//		//출력: 다음 달 가장 많은 선물을 받는 사람의 선물 갯수
//		//두 사람이 선물교환 -> 더 많은 선물 준 사람이 다음 달에 +1선물얻음
//		//두사람끼리 교환기록x,교환 횟수 동일 -> 선물지수 높은 사람이 다음달에 +1선물얻음
//		//선물지수도 같을 경우 선물못얻음
//		//선물지수 : 준 선물 - 받은 선물
//		
//		//개인끼리 각각 준 선물과 받은 선물 개수 기록 필요
//		//split사용하여 주고 받은 사람의 배열 생성
//		//map에 사람이름을 키로 주고 받은 갯수를 값으로 저장 => 선물지수로 사용.
//		
//		//a,b서로 주고 받은 횟수 구하려면 friends랑 gifts를 먼저 정렬해야 되나?
//		
//		Map<String,Integer> giveMap = new HashMap<>();
//		Map<String,Integer> gainMap = new HashMap<>();
//		Map<String[],Integer> ra = new HashMap<>();
//		for(int i = 0; i < friends.length; i++) {
//			
//			giveMap.put(friends[i], 0);
//			gainMap.put(friends[i], 0);
//		}
//		
//		for(int i = 0; i < gifts.length; i++) {
//			
//			String[] giveTakeArr = gifts[i].split(" ");
//			String giver = giveTakeArr[0];
//			String taker = giveTakeArr[1];
//			
//			giveMap.replace(giver, giveMap.get(giver) + 1);
//			gainMap.replace(taker, gainMap.get(taker) + 1);
//		}
//		
//	}
//}
