package leve1.d260716;

import java.util.Arrays;

public class Exam73Re_2 {//공원 산책
	public static void main(String[] args) {//어제꺼에서 while문 조건식 수정
		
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
		//출력 : 마지막 위치
		//park에 따라서 2차원 배열 생성
		//장애물을 1 길을 0으로 표현
		//park의 s는 시작지점
		
		//시작 지점 배열 구하기
		//2차원배열 형태 구하기
		//시작지점에서 명령어 입력하며 나아가기
		//못가면 명령무시후 다음 명령
		
		int[] location = new int[2];
		//2차원인덱스 routes[0]에서 park[0]으로 교체
		int[][] parkState = new int[park.length][park[0].length()];
		
		for(int i = 0; i < park.length; i++) {
			
			String[] parkArr = park[i].split("");
			
			for(int j = 0; j < park[0].length(); j++) {
				
				String routeState = parkArr[j];
				
				if(routeState.equals("O")) {
					parkState[i][j] = 0;
				}else if(routeState.equals("X")) {
					parkState[i][j] = 1;
				}else {
					parkState[i][j] = 0;
					location[0] = i;
					location[1] = j;
				}
			}
		}
		
//		System.out.println(Arrays.deepToString(parkState));
		
		int[] prevLocation = Arrays.copyOf(location, location.length);
		
		for(int i = 0; i < routes.length; i++) {
			
			String[] move = routes[i].split(" ");
			
			String direction = move[0];
			int distance = Integer.parseInt(move[1]);
			
			//상하좌우 인덱스 초과 or 막혀있을 시 해당 명령 실패로 간주
			int circuitCnt = 0;
			
			//circuitCnt <= distance에서 수정
			while(circuitCnt < distance) {
				
				if(direction.equals("N")) {
					
					if(location[0] - 1 >= 0) {
						location[0]--;
						if(parkState[location[0]][location[1]] == 1) {
							location[0] = prevLocation[0];
							break;
						}
					}else {
						break;
					}
				}else if(direction.equals("S")) {
					
					if(location[0] + 1 <= parkState.length - 1) {
						location[0]++;
						if(parkState[location[0]][location[1]] == 1) {
							location[0] = prevLocation[0];
							break;
						}
					}else {
						break;
					}
				}else if(direction.equals("W")) {
					
					if(location[1] - 1 >= 0) {
						location[1]--;
						if(parkState[location[0]][location[1]] == 1) {
							location[1] = prevLocation[1];
							break;
						}
					}else {
						break;
					}
				}else {
					
					if(location[1] + 1 <= parkState[0].length -1) {
						location[1]++;
						if(parkState[location[0]][location[1]] == 1) {
							location[1] = prevLocation[1];
							break;
						}
					}else {
						break;
					}
				}
				
				circuitCnt++;
			}
			
			if(circuitCnt != distance) {
				location[0] = prevLocation[0];
				location[1] = prevLocation[1];
			}else {
				prevLocation[0] = location[0];
				prevLocation[1] = location[1];
			}

//			if(parkState[location[0]][location[1]] == 1) {
//				location[0] = prevLocation[0];
//				location[1] = prevLocation[1];
//			}else {
//				prevLocation[0] = location[0];
//				prevLocation[1] = location[1];
//			}
		}
		
		return location;
	}

}
