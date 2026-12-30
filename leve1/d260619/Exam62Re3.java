package leve1.d260619;

public class Exam62Re3 {//노란불 신호등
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
		//문자로 이어붙이고 같은 인덱스에서 모두 같은 답이 나오는지 판단
		String[] stateStringArr = new String[signals.length];
		
		for(int i = 0; i < signals.length; i++) {
			
			StringBuilder sb = new StringBuilder();
			
			for(int j = 0; j < signals[0].length; j++) {
				
				int circuitCnt = signals[i][j];
					
				if(j == 0) {
					sb.append("초".repeat(circuitCnt));
				}else if(j == 1) {
					sb.append("노".repeat(circuitCnt));
				}else if(j == 2) {
					sb.append("빨".repeat(circuitCnt));
				}
				
			}
			
			int needCircuitCnt = (int)Math.ceil(20 / sb.length());
			String oneCircuitString = sb.toString();
			//한번의 순회로 sb에 문장이 만들어졌으니까 -1회 차감
			sb.append(oneCircuitString.repeat(needCircuitCnt - 1));
			
			if(sb.length() > 20) {
				sb.delete(20,sb.length());
			}
			
			stateStringArr[i] = sb.toString();
		}
		
//		int time = 1;
		
//		for(int i = 0; i <stateStringArr.length; i++) {
			//1-1
//			char stdLightState = stateStringArr[i].charAt(time - 1);
//			boolean isAllEquals = true;
//			
//			for(int j = i + 1; j < stateStringArr.length; j++) {
//				
//				char compareLightState = stateStringArr[j].charAt(time -1);
//				
//				if(stdLightState != compareLightState) {
//					isAllEquals = false;
//					break;
//				}	
//			}
//			time++;
//			
//			if(isAllEquals) break;
			//1-2
//			while(time <= 20) {
//				boolean isAllEquals = true;
//				char stdLightState = stateStringArr[i].charAt(time - 1);
//				
//				for(int j = i + 1; j < stateStringArr.length; j++) {
//					char compareLightState = stateStringArr[j].charAt(time -1);
//					
//					if(stdLightState != compareLightState) {
//						isAllEquals = false;
//						break;
//					}
//				}
//				time++;
//			}
//		}
		int time = 1;
		
		while(time <= 20) {
			boolean isAllEqual = true;
			char prevChar = stateStringArr[0].charAt(time - 1);
			for(int i = 1; i < stateStringArr.length; i++) {
				char timeChar = stateStringArr[i].charAt(time - 1);
				if(prevChar != timeChar) {
					isAllEqual = false;
					break;
				}
			}
			
			if(isAllEqual) break;
			
			time++;
		}
		return time;
	}

}
