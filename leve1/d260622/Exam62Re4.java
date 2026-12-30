//package leve1.d260622;
//
//public class Exam62Re4 {//노란불 신호등
//	public static void main(String[] args) {
//		
//	}
//	public static int solution(int[][] signals) {
//		//signals[0] =>0번 신호등 signals[1] =>1번 신호등
//		//signals[0][x] => 초노빨 순서
//		//기준 신호등 하나를 잡고 각 신호등의 원소들을 문자열형태로 변환
//		//ex) 초초초빨빨노노노노
//		//각 신호등과 해당 인덱스 비교후 boolean배열로 저장
//		//boolean[총 인덱스 수][신호등 갯수]
//		StringBuilder stdSb = new StringBuilder();
//		
//		for(int i = 0; i < signals.length; i++) {
//			
//			StringBuilder compareSb = new StringBuilder();
//			
//			for(int j = 0; j < signals[0].length; j++) {
//				
//				String state;
//				int circuit = signals[i][j];
//				
//				if(j == 0) state = "초";
//				else if(j == 1) state = "노";
//				else state = "빨";
//				
//				if(i == 0) {
//					for(int k = 0; k < circuit; k++) {
//						stdSb.append(state);
//					}
//				}else {
//					compareSb.append(state);
//				}
//			}	
//		}
//	}
//	
//}
