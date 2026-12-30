package leve1.d260715;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Exam72Re2 {//달리기 경주
	
	public static void main(String[] args) {
		String[] players1 = {"mumu", "soe", "poe", "kai", "mine"};
		String[] callings1 = {"kai", "kai", "mine", "mine"};
		System.out.println(Arrays.toString(solution(players1, callings1)));
	}
	
	public static String[] solution(String[] players, String[] callings) {
		//출력 : 최종 순위 배열 출력
		//바로 앞 선수 추월시 이름 부름
		
		//선수의 위치를 숫자로 나타내고 선수 이름이 불릴 때마다 앞사람보다 크도록 점수 변경
		//map(선수이름,순위)
//		int[] playerLocation = new int[players.length];
//		
//		for(int i = 0; i < playerLocation.length; i++) {
//			playerLocation[i] = i;
//		}
		
		//player를 List로 담아두고 이름이 불릴때마다 인덱스끼리 위치변경
//		List<String> playerList = Arrays.stream(players).toList();//이건 왜 안되지?
		//인터페이스라서 list객체가 생성이 안되어서 인가?
		List<String> playerList = new ArrayList<>();
		
		for(int i = 0; i < players.length; i++) {
			playerList.add(players[i]);
		}
		
		for(int i = 0; i < callings.length; i++) {
			
			String name = callings[i];
			
			int callPlayerIdx = playerList.indexOf(name);
			int frontPlayerIdx = callPlayerIdx -1;
			
			String temp = playerList.get(frontPlayerIdx);
			playerList.set(frontPlayerIdx, name);
			playerList.set(callPlayerIdx, temp);
		}
		
		return playerList.toArray(String[] :: new);
		
	}
	
}
