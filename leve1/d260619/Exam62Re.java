package leve1.d260619;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Exam62Re {//노란불 신호등 //아...나의 정성들어간 쓰레기...ㅠㅠ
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
		//20초이하로 루프돌리기
		//각 초마다 각 신호등 상태 확인하기
		//만약 20초 이하라도 모든 신호등이 노란색일 경우 break걸어서 빠져나오게 하기
		//각 배열만 펼치기 <초, (신호등 번호 , 신호등 상태 쌍)>
		Map<Integer,List<TrafficLight>> eachLightStateMap = new HashMap<>();
		
		for(int i = 0; i < signals.length; i++) {
			
			List<TrafficLight> lightList = new ArrayList<>();
			
			int time = 1;
			
			for(int j = 0; j < signals[0].length; j++) {
				
				int colorCycle = signals[i][j];
				String state;
				
				if(j == 0) state = "green";
				else if(j == 1) state = "yellow";
				else state = "red";
				
				for(int k = 0; k < colorCycle; k++) {
					int lightNum = i + 1;
					TrafficLight light = new TrafficLight(lightNum,state);
					
					lightList.add(light);
					eachLightStateMap.put(time, lightList);
					time++;
				}	
			}
		}
		
		int firstEqualTime = 0;
		
		for(int i = 0; i < eachLightStateMap.size(); i++) {
			List<TrafficLight> equalTimeStateList = eachLightStateMap.get(i);
			
			boolean isEqualState = true;
			String prevState = equalTimeStateList.get(i).getState();
			
			for(int j = 0; j < equalTimeStateList.size(); j++) {
				
				String compareState = equalTimeStateList.get(i).getState();
				
				if(!prevState.equals(compareState)) {
					isEqualState = false;
				}
				if(!isEqualState) break;
			}
			
			if(isEqualState) {
				firstEqualTime = i;
				break;
			}
		}
		
		return firstEqualTime;
	}
	
	

}

class TrafficLight{
	private int num;
	private String state;
	
	public TrafficLight(int num, String state) {
		this.num = num;
		this.state = state;
	}
	
	public int getNum() {
		return this.num;
	}
	
	public String getState() {
		return this.state;
	}
}
