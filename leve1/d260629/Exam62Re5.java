package leve1.d260629;

import java.util.ArrayList;
import java.util.List;

public class Exam62Re5 {//노란불 신호등
	public static void main(String[] args) {
		
		int[][] signals1 = {{2,1,2},{5,1,1}};
		System.out.println(solution(signals1));
		System.out.println("-------------------");
		
		int[][] signals2 = {{2,3,2},{3,1,3},{2,1,1}};
		System.out.println(signals2);
		System.out.println("-----------------------");
		
		int[][] signals3 = {{3,3,3},{5,4,2},{2,1,2}};
		System.out.println(solution(signals3));
		System.out.println("--------------------------");
		
		int[][] signals4 = {{1,1,4},{2,1,3},{3,1,2},{4,1,1}};
		System.out.println(solution(signals4));
		System.out.println("--------------------------");
	}
	public static int solution(int[][] signals) {
		//최소공배수 구하기?
		//노란불 주기 : 첫번째 노란불까지의 시간 +전체주기
		//각 불의 주기는 1초이상 18초이하
		//모든 불을 지나는 한 주기는 3초이상 20초이하
		
		//List를 사용하여 각 신호등의 시간당 상태 집어넣기
		//다음 신호등의 상태를 List에 덮어씌우면서? 중복되는 상태가 아닌경우 해당 인덱스의 데이터 삭제
		//200초 이내로 제한?
		List<String> stateList = new ArrayList<>();
		
		for(int i = 0; i < signals.length; i++) {
			
			if(i == 0) {
				
				int idx = 0;
				int circuit = signals[i][idx++];
				
				for(int j = 0; j < circuit; j++) {
					
					String state;
					
					if(idx == 0) {
						state = "green";
					}else if(idx == 1) {
						state = "yellow";
					}else {
						state = "red";
					}
					
					stateList.add(state);
				}
				
				if(idx == signals[0].length && stateList.size() <= 200) {
					idx = 0;
				}
			}else {
				
				
				for(int k = 1; k < signals[0].length; k++) {
					
					int count = 0;
					int idx2 = 0;
					String compareState;
					
					if(idx2 == 0) {
						compareState = "green";
					}else if(idx2 == 1) {
						compareState = "yellow";
					}else {
						compareState = "red";
					}
					
					if(!stateList.get(count).equals(compareState)) {
						stateList.set(count++, "fail");
					}
					if(count >200) continue;
				}
			}
		}
		
		int blackOut = -1;
		int time = 1;
		
		for(String coinside : stateList) {
			
			if(!coinside.equals("fail")) {
				
				blackOut = time;
				break;
			}else {
				time++;
			}
		}
		
		return blackOut;
		
	}
}
