//package leve1.d260619;
//
//public class Exam62 {//노란 신호등
//	public static void main(String[] args) {
//		
//		int[][] signals1 = {{2,1,2},{5,1,1}};
//		System.out.println(solution(signals1));
//		System.out.println("-------------------");
//		
//		int[][] signals2 = {{2,3,2},{3,1,3},{2,1,1}};
//		System.out.println(signals2);
//		System.out.println("-----------------------");
//		
//		int[][] signals3 = {{3,3,3},{5,4,2},{2,1,2}};
//		System.out.println(solution(signals3));
//		System.out.println("--------------------------");
//		
//		int[][] signals4 = {{1,1,4},{2,1,3},{3,1,2},{4,1,1}};
//		System.out.println(solution(signals4));
//		System.out.println("--------------------------");
//		
//		
//	}
//	public static int solution(int [][] signals) {
//		//신호등은 2개이상 5개이하
//		//각 신호등 신호주기 배열(2차원배열) : 초 노 빨 순서
//		//각 주기는 1초이상 18초이하
//		//모든 주기의 합은 3초이상 20초이하
//		
//		//각 주기마다 노란불까지 오는 시간을 구하고 같지 않으면
//		//빨간불까지 마저 더한 후 같은 시간이 나올때까지 반복
//		
//		//배열형태로 각 신호등마다 노란불까지 도달하는 시간 저장
//		//처음으로 배열에서 같은 수가 나온 경우 그 수를 리턴
//		//마지노선은 20초 이하
//		//20초 초과시 주기 반복 종료
//		
////		int minCircuitCnt;
////		
////		for(int i = 0; i < signals.length; i++) {
////			
////			int circuitTotalTime = 0;
////			
////			for(int j = 0; j < signals[0].length; j++) {
////				
////				circuitTotalTime += signals[i][j];
////				
////				if(i == 0) {
////					
////					if(j == signals[i].length -1) {
////						minCircuitCnt = (int)Math.ceil(20 / circuitTotalTime);
////					}
////				}else {
////					int eachLightCircuitCnt = (int)Math.ceil(20 / circuitTotalTime);
////					if(minCircuitCnt > eachLightCircuitCnt ) {
////						minCircuitCnt = eachLightCircuitCnt;
////					}
////				}
////			}
////		}
////		int[][] yellowTime = new int[signals.length][minCircuitCnt];
//		
//		
//		
//	}
//
//}
