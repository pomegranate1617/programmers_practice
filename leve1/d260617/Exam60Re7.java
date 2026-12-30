//package leve1.d260617;
//
//import java.util.HashMap;
//import java.util.Iterator;
//import java.util.Map;
//import java.util.Set;
//
//public class Exam62Re7 {//실패율
//	public static void main(String[] args) {
//		
//	}
//	public static int[] solution(int n, int[] stages) {
//		//실패율 : 실패자 / 도달한 자(= 실패자 + 통과자)
//		//실패자 = stages[i]의 숫자와 스테이지 숫자가 같은 사람
//		//통과자 = stage[i]의 숫자가 해당 스테이지보다 큰 사람
//		//도달한 자 = stage[i]가 해당 스테이지의 숫자와 같거나 큰 사람(실패자 + 통과자)
//		//실패율 높은 스테이지부터 내림차순
//		//실패율 같을 경우 스테이지 숫자로 오름차순
//		//전체 이용자수 = stages.length
//		
//		int[] failCnt = new int[n + 2];
//		int[] passCnt = new int[n + 1];
//		
//		//인덱스 변수 선언해서 증가시키는거랑 for문 돌리면서 인덱스증가시키는거랑
//		//시간 차이가 있나?
//		//방법1)
//		int stagesIdx = 0;
//		
//		for(int i = 1; i < stages.length; i++) {
//			
//			int reachStages = stages[stagesIdx];
//			
//			if(i < reachStages) {
//				passCnt[i]++;
//			}
//			
//			if(i == reachStages) {
//				failCnt[i]++;
//				break;
//			}
//			
//			stagesIdx++;
//		}
//		
//		//방법2)
////		for(int i = 0; i < stages.length; i++) {
////			
////			int reachStages = stages[i];
////			
////			for(int j = 1; j < reachStages; j++) {
////				passCnt[j]++;
////			}
////			
////			failCnt[reachStages]++;
////		}
//		
//		Map<Integer,Double> failPercentMap = new HashMap<>();
//		
//		for(int i = 1; i < passCnt.length; i++) {
//			
//			int reachCnt = failCnt[i] + passCnt[i];
//			double failPercent = failCnt[i] / reachCnt;
//			
//			failPercentMap.put(i, failPercent);
//		}
//		
//		Set<Map.Entry<Integer, Double>> entrySet = failPercentMap.entrySet();
//		Iterator<Map.Entry<Integer, Double>> entryIter = entrySet.iterator();
//		
//		int[] sortStages = new int[n];
//		
//		double prevEntryValue = 0.0;
//		int prevEntryKey = 0;
//		//entry순회로는 잘해봐야 변수로 저장해둔 전 entry꺼 밖에 확인 불가능
//		//배열로 레벨을 저장해 놓았다고 해도 for문으로 다시 돌려야 함...
//		// =>while문 쓴 의미가 없는거 같음...
//		
//		while(entryIter.hasNext()) {
//			Map.Entry<Integer, Double> entry = entryIter.next();
//			//계속풀기
//			double entryValue = entry.getValue();
//			for(int i = 0; i < sortStages.length; i++) {
//				if(entryValue > sortStages[i]) {
//					
//				}
//			}
//			
//		}
//		
//	}
//}



