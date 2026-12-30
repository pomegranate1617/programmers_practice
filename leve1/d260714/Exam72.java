package leve1.d260714;

import java.util.Arrays;

public class Exam72 {//달리기 경주//시간초과로 틀림...
	public static void main(String[] args) {
		
		String[] players1 = {"mumu", "soe", "poe", "kai", "mine"};
		String[] callings1 = {"kai", "kai", "mine", "mine"};
		System.out.println(Arrays.toString(solution(players1, callings1)));
		
		String[] callings2 = {"soe","poe","mine","mine","poe","kai","kai"};
		System.out.println(Arrays.toString(solution(players1, callings2)));
	}
	public static String[] solution(String[] players, String[] callings) {
		//출력 : 최종 순위 배열 출력
		//바로 앞 선수 추월시 이름 부름
		String[] finalRank = Arrays.copyOf(players, players.length);
		
		for(int i = 0; i < callings.length; i++) {
			
			String callPeople = callings[i];
			
			for(int j = 0; j < finalRank.length; j++) {
				
				if(finalRank[j].equals(callPeople)) {
					
					String temp = finalRank[j];
					finalRank[j] = finalRank[j - 1];
					finalRank[j - 1] = temp;
					break;
				}
			}
		}
		
		return finalRank;
	}

}
