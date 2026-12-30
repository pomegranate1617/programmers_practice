package level2.d260819;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Exam3Re3 {//기능개발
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
		//각 기능의 개발 속도는 모두 다름
		//앞 인덱스의 기능이 개발이 안되었으면 앞 기능 개발 완료시까지 기다린 후
		//함께 배포
		//리턴할 배열의 길이 = 배포 횟수 , 배열의 원소 = 해당 날에 배포한 기능 수
		
		//앞기능 개발x시 저장해 놓을 곳 필요
		//우선순위가 높은 데이터 부터 빠져나오도록 PriorityQueue사용
		//offer : 개발 우선순위가 낮은 기능이 높은 기능보다 먼저 개발되었을 경우 저장
		//poll : 우선 순위 높은 기능이 개발되었을 경우 큐에 저장해 놓은 기능 같이 빼서 배포
		
//		int[] endDay = new int[progresses.length];
//		
//		int maxDay = (int)Math.ceil((100 - progresses[0]) / speeds[0]);
//		int minDay = maxDay;
//		
//		for(int i = 1; i < progresses.length; i++) {
//			endDay[i] = (int)Math.ceil((double)(100 - progresses[i]) / speeds[i]);
//			if(endDay[i] > maxDay) maxDay = endDay[i];
//			if(endDay[i] < minDay) minDay = endDay[i];
//		}
//		
//		PriorityQueue<Integer> endQueue = new PriorityQueue<>();
//		List<Integer> dayDeployList = new ArrayList<>();
//		
//		int day = minDay;
//		int orderIdx = 0;
//		
//		while(day <= maxDay) {
//			for(int i = 0; i < endDay.length; i++) {
//				if(endDay[i] == day && endDay[i] != orderIdx ) {
//					endQueue.offer(i);
//				}
//			}
//			day++;
//		}
		
		Map<Integer, Integer> dayJoinMap = new HashMap<>();
//		Set<Integer> endDaySet = new HashSet<>();
		
		for(int i = 0; i < progresses.length; i++) {
			
			int endDay = (int)Math.ceil((double)(100 - progresses[i]) / speeds[i]);
			
			dayJoinMap.put(i, endDay);
			
//			if(!endDaySet.contains(progressDay)) {
//				endDaySet.add(progressDay);
//			}
		}
		
		int orderIdx = 0;
		
		while(true) {
			int endDay = dayJoinMap.get(orderIdx);
			
//			for(int i = 0 ; )
		}
		
		
		
	}

}
