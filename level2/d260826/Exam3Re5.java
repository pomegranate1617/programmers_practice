package level2.d260826;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class Exam3Re5 {//기능 개발
	public static void main(String[] args) {
		int[] progresses1 = {93,30,55};
		int[] speeds1 = {1,30,5};
		System.out.println(Arrays.toString(solution(progresses1, speeds1)));
		System.out.println("-------------------------------------------");
		
		int[] progresses2 = {95, 90, 99, 99, 80, 99};
		int[] speeds2 = {1, 1, 1, 1, 1, 1};
		System.out.println(Arrays.toString(solution(progresses2, speeds2)));
		System.out.println("----------------------------------------");
		
	}
	
	public static int[] solution(int[] progresses, int[] speeds) {
		//priorityQue사용해서 우선순위 높은 순서대로 빼기
		//꺼내야 하는 순서가 아니면 다시 큐에 집어넣기
		
		//출력 
		//배열길이 = 총 배포횟수
		//배열의 원소 = 1회배포당 배포된 기능 수
		
		
		Map<Integer, List<Integer>> endDayMap = new HashMap<>();
		//Integer = 끝난 날짜, List<Integer> = 같은 날짜에 끝난 작업들의 리스트
		
		for(int i = 0; i < progresses.length; i++) {
			//작업 종료일 계산
			int endDay = (int)Math.ceil((double)(100 - progresses[i]) / speeds[i]);
			
			//map에 종료일이 같은 것끼리 묶어서 저장
			if(endDayMap.containsKey(endDay)) {
//				System.out.println("인덱스 추가되기 전 리스트 목록 : " + endDayMap.get(endDay));
				endDayMap.get(endDay).add(i);
//				System.out.println("인덱스 추가된 리스트 목록 : " + endDayMap.get(endDay));
			}else {
				List<Integer> idxList = new ArrayList<>();
				idxList.add(i);
				endDayMap.put(endDay,idxList);
			}	
		}
		
		List<Integer> endDayList = endDayMap.keySet().stream().sorted().toList();//끝난 날짜 리스트
		PriorityQueue<Integer> waitQueue = new PriorityQueue<>();//먼저 끝난 작업 저장
		
//		System.out.println(Arrays.toString(endDayList.toArray()));
		List<Integer> deployList = new ArrayList<>();//정답을 저장할 리스트
		
		int orderIdx = 0;
		
		for(int i = 0; i < endDayList.size(); i++) {
			
			int day = endDayList.get(i);
//			System.out.println("날짜:" + day);
			List<Integer> idxList = endDayMap.get(day);
//			System.out.print("해당 날짜의 리스트:");
//			System.out.println(Arrays.toString(idxList.toArray()));
			
			for(int idx : idxList) {
				waitQueue.offer(idx);
			}
			
//			System.out.print("큐 목록 : ");
//			for(int idx : waitQueue) {
//				System.out.print(idx + " ");
//			}
//			System.out.println();
			
			
			int deployCnt = 0;//한 날짜에 배포한 기능 수
			
			while(true) {
				
				try {
					int outIdx = waitQueue.poll();
//					System.out.println("큐에서 빼온 인덱스 " + outIdx);
					if(outIdx == orderIdx) {
						deployCnt++;
						orderIdx++;
						continue;
					}else if(outIdx != orderIdx){
						waitQueue.offer(outIdx);//뺀거 다시 집어넣기
						break;
					}
				}catch(Exception e) {
					break;
				}
				
				
//				if(outIdx == orderIdx) {
//					deployCnt++;
//					orderIdx++;
//					continue;
//				}else if(outIdx != orderIdx || waitQueue.isEmpty()){
//					waitQueue.offer(outIdx);//뺀거 다시 집어넣기
//					break;
//				}
			}
			
			if(deployCnt > 0) {
				deployList.add(deployCnt);
			}
			
		}
		
		return deployList.stream().mapToInt(num -> {
			int unboxNum = num;
			return unboxNum;
		}).toArray();
		
	}

}
