package level2.d260818;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

public class Exam3Re {
	public static void main(String[] args) {
		int[] progresses1 = {93,30,55};
		int[] speeds1 = {1,30,5};
		System.out.println(Arrays.toString(solution(progresses1, speeds1)));
		System.out.println("-------------------------------------------");
		
		int[] progresses2 = {95, 90, 99, 99, 80, 99};
		int[] speeds2 = {1, 1, 1, 1, 1, 1};
		System.out.println(Arrays.toString(solution(progresses2, speeds2)));
	}
	
	public static int[] solution(int[] progresses, int[] speeds) {
		//반드시 우선도에 따라 배포
		//개발시간은 각각 다름
		//배열의 길이 = 배포횟수
		//배열의 원소 = 하루 당 배포한 기능
		
		//사용 자료구조: 우선순위큐
		//각 기능의 작업일수를 구하기
		//앞기능 개발 x시 큐에 담아두고 앞기능 개발시 꺼내기
		//앞기능 개발 완료시 큐에 저장된 데이터들의 순서가 앞기능과 
		//연속적으로 이어지는지 확인
		
//		Map<Integer, Integer> indexJoinMap = new HashMap<>();
//		
//		for(int i = 0; i < progresses.length; i++) {
//			int progressTime = (int)Math.ceil((100 - progresses[i]) / speeds[i]);
//			indexJoinMap.put(progressTime,i);
//		}progressTime이 겹치는 경우가 생겨서 안됨..
		
		List<Integer> dayList = new ArrayList<>();
//		int[] dayArr = new int[progresses.length];
		
		for(int i = 0; i < progresses.length; i++) {
//			dayArr[i] = (int)Math.ceil((double)(100 - progresses[i]) / speeds[i]);
			int day = (int)Math.ceil((double)(100 - progresses[i]) / speeds[i]);
			dayList.add(day); 
		}
		
		int min = dayList.get(0);
		int minIdx = 0;
		int nextOrderIdx = 0;
		
		PriorityQueue<Integer> programQueue = new PriorityQueue<>();
		List<Integer> dayDeployList = new ArrayList<>();
		
		while(!dayList.isEmpty()) {
			
			 for(int i = 0; i < dayList.size(); i++) {
				 
				 int day = dayList.get(i);
				 
				 if(day < min &&  day != -1) {
					 min = day;
					 minIdx = i;
				 }
			 }
			 
			 int endDeployCnt = 0;
			 
			 if(minIdx == nextOrderIdx) {
				 //올바른 순서로 작업이 끝났을 경우
				 endDeployCnt++;
				 nextOrderIdx++;
				 //스택 확인
				 while(true) {
					 if(!programQueue.isEmpty()) {
						 int outIdx = programQueue.poll();
						 
						 if(outIdx == nextOrderIdx) {
							 endDeployCnt++;
							 nextOrderIdx++;
						 }else {
							 break;
						 }
					 }else {
						 break;
					 }
				 }
				 
				 dayDeployList.add(endDeployCnt);
			 }else {
				 //뒷기능이 먼저 개발 되었을 경우
				 programQueue.offer(minIdx);
			 }	 
		}
		
		return dayDeployList.stream().mapToInt(idx -> {
			int intDay = idx;
			return intDay;
		}).toArray();
		
	}
}
