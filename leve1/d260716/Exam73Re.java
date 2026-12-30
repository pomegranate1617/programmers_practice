package leve1.d260716;

import java.util.Arrays;

public class Exam73Re {//공원산책
	public static void main(String[] args) {
		
		String[] park1 = {"SOO","OOO","OOO"};
		String[] routes1 = {"E 2","S 2","W 1"};
		System.out.println(Arrays.toString(solution(park1, routes1)));
		System.out.println("--------------------------------");
		
		String[] park2 = {"SOO","OXX","OOO"};
		String[] routes2 = {"E 2","S 2","W 1"};
		System.out.println(Arrays.toString(solution(park2, routes2)));
		System.out.println("---------------------------");
		
		String[] park3 = {"OSO","OOO","OXO","OOO"};
		String[] routes3 = {"E 2","S 3","W 1"};
		System.out.println(Arrays.toString(solution(park3, routes3)));
		System.out.println("---------------------------------");
	}
	public static int[] solution(String[] park, String[] routes) {
		//출력 : 최종 위치 좌표
		//벽에 가로막히거나 공원 좌표를 넘어설 경우 이동전 위치로 돌아온 다음
		//다음 이동 명령을 따름
		//시작위치 : S , 이동가능 : O , 장애물 : X
		
		int[] location = new int[2];//현재 위치
		
		//시작 위치 확인
		for(int i = 0; i < park.length; i++) {
			
			if(park[i].contains("S")) {
				
				location[0] = i;
				location[1] = park[i].indexOf("S");
				break;
			}
		}
		//이전 위치 저장
		int[] prevLocation = Arrays.copyOf(location, location.length);
		
		for(int i = 0; i < routes.length; i++) {
			
			String[] commandArr = routes[i].split(" ");
			String direction = commandArr[0];
			int distance = Integer.parseInt(commandArr[1]);
			
			int circuitCnt = 0;
			
			//다른 사람 코드 : 직접 인덱스를 조작하기 보다는 위치 좌표를 각각 int형으로 받아
			//인덱스 범위를 넘어서도 오류가 나는 일이 없고 계산전 outBounds되는지 확인할 
			//필요가 없어짐
			// => 코드 중복 없이 계산이 다 끝난 후 공원의 공간을 넘어서는 위치인지 
			//한꺼번에 체크 가능
			while(circuitCnt < distance) {
				
				if(direction.equals("N")) {
					
					if(location[0] - 1 >= 0) {
						location[0]--;
					}else {
						break;
					}
				}else if(direction.equals("S")) {
					
					if(location[0] + 1 < park.length) {
						location[0]++;
					}else {
						break;
					}
				}else if(direction.equals("W")) {
					
					if(location[1] - 1 >= 0) {
						location[1]--;
					}else {
						break;
					}
				}else {
					
					if(location[1] + 1 < park[0].length()) {
						location[1]++;
					}else {
						break;
					}
				}
				
				
				//X만나면 이전 위치로 돌아가기
				if(park[location[0]].charAt(location[1]) == 'X') {
					
					location[0] = prevLocation[0];
					location[1] = prevLocation[1];
					break;
				}
				
				circuitCnt++;
			}
			
			
			//온전히 순회했으면 새 위치로 고정 중간에 빠져나왔으면 명령미이행으로 간주하고 이전 위치로 돌아가기
			if(circuitCnt == distance) {
				
				prevLocation[0] = location[0];
				prevLocation[1] = location[1];
			}else {
				
				location[0] = prevLocation[0];
				location[1] = prevLocation[1];
			}
		}
		
		return location;
	}
}
