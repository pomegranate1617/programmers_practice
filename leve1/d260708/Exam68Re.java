//package leve1.d260708;
//
//import java.util.HashMap;
//import java.util.Map;
//
//public class Exam68Re {//가장 많이 받은 선물
//	public static void main(String[] args) {
//		
//	}
//	public static int solution(String[] friends, String[] gifts) {
//		//비교 우선 순위 : 준 선물의 개수 > 선물지수 =>둘다 같으면 다음달 선물 x
//		
//		//출력 : 가장 선물을 많이 받을 사람의 선물개수
//		//필요
//		//1.각 사람의 전체 보낸선물,받은 선물 개수 =>선물지수
//		//2.1:1로 받고 보낸 선물 개수
//		Map<String, Map<String,Integer>> giveMap = new HashMap<>();
//		//키:각 사람,키: 각사람(키)과 주고받은 선물 계산(준선물 - 받은선물) 
//		//선물 지수 : 각 사람과 주고 받은 선물양 계산들의 합
//		for(int i = 0; i < friends.length; i++) {
//			giveMap.put(friends[i], new HashMap<>());
//		}
//		
//		for(int i = 0; i < gifts.length; i++) {
//			String[] giveNTakeArr = gifts[i].split(" ");
//			String giver = giveNTakeArr[0];
//			String taker = giveNTakeArr[1];
//			
////			int giveCnt = giveMap.get(giver).get(taker)[];
////			giveMap.replace(giver, ta)
//		}
//	}
//
//}
