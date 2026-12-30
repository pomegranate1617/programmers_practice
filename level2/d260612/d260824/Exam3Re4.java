package level2.d260824;

import java.util.Arrays;
import java.util.HashSet;
import java.util.PriorityQueue;
import java.util.Set;

public class Exam3Re4 {//기능 개발
//	public static void main(String[] args) {
//		int[] progresses1 = {93,30,55};
//		int[] speeds1 = {1,30,5};
//		System.out.println(Arrays.toString(solution(progresses1, speeds1)));
//		System.out.println("-------------------------------------------");
//		
//		int[] progresses2 = {95, 90, 99, 99, 80, 99};
//		int[] speeds2 = {1, 1, 1, 1, 1, 1};
//		System.out.println(Arrays.toString(solution(progresses2, speeds2)));
//	}
	
//	public int[] solution(int[] progresses, int[] speeds) {
//		//PriorityQueue사용
//		//큐에 들어가는 데이터 = 순서에 맞지 않는 데이터
//		//순서 확인을 위한 변수 필요
//		PriorityQueue<Integer> idxQue = new PriorityQueue<>();//우선순위 높은 순으로 빼기
//		int[] developDayArr = new int[progresses.length];//각 기능마다 걸린시간 배열
////		Set<Integer> endDaySet = new HashSet<>();//같은 종료일은 중복저장 x
//		
//		//걸린 시간 저장
//		for(int i = 0; i < progresses.length; i++) {
//			
//			developDayArr[i] = (int)Math.ceil((double)(100 - progresses[i]) / speeds[i]);
//			
////			if(!endDaySet.contains(developDayArr[i])) {
////				endDaySet.add(developDayArr[i]);
////			}
//		}
//		
//		
////		endDaySet.stream().sorted((day1, day2) -> Integer.compare(day1, day2)).peek(null)
//		
//		
//	}

}
