package leve1.d260714;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Exma72Re {//달리기 경주 //시간초과
	public static void main(String[] args) {
		
		String[] players1 = {"mumu", "soe", "poe", "kai", "mine"};
		String[] callings1 = {"kai", "kai", "mine", "mine"};
		System.out.println(Arrays.toString(solution(players1, callings1)));
	}
	
	public static String[] solution(String[] players, String[] callings) {
		//출력 : 최종 순위 배열 출력
		//바로 앞 선수 추월시 이름 부름
		List<String> playerList = new ArrayList<>();
		
		for(int i = 0; i < players.length; i++) {
			playerList.add(players[i]);
		}
		
		for(int i = 0; i < callings.length; i++) {
			
			String callPlayer = callings[i];
			
			int idx = playerList.indexOf(callPlayer);
			
			String temp = playerList.get(idx);
			playerList.set(idx, playerList.get(idx - 1));
			playerList.set(idx - 1, temp);
		}
		
		String[] finalLank = playerList.toArray(String[] :: new);
		
		return finalLank;
	}
}
