package level2.d260811;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

public class Exam3 {//기능개발 //스택.큐관련문제
	public static void main(String[] args) {
		
		int[] progresses1 = {93,30,55};
		int[] speeds1 = {1,30,5};
		System.out.println(Arrays.toString(solution(progresses1, speeds1)));
		System.out.println("-------------------------------------------");
		
		int[] progresses2 = {95, 90, 99, 99, 80, 99};
		int[] speeds2 = {1, 1, 1, 1, 1, 1};
		System.out.println(Arrays.toString(solution(progresses2, speeds2)));
	}
	public static  int[] solution(int[] progresses, int[] speeds) {
		//뒷순서에 있는 기능이 먼저 완성된 경우 앞순서가 완료될때까지 기다리고 함께 배포
		//배포는 하루에 한번만
		//각 배포마다 몇개의 기능이 배포되는지를 배열에 담아 리턴
		
		//배열길이 = 배포횟수
		//배열의 원소 = 당일 배포된 기능의 갯수
		
		//순서없이 들어오니까 큐를 사용할지 스택을 사용할지 모르겠음....
		//우선순위 낮은것들이 먼저 개발되었을 때 저장해 두어야 함
		//스택으로 저장하면 먼저 들어온것들이 바닥에 깔려서 저장된 데이터들을 
		//한꺼번에 다 꺼내는게 힘드므로 큐 사용
		//큐사용(먼저 들어온것이 먼저 나가야 되므로,중간기능이 빠졌을때 나중개발된게 먼저 빠지지 않게)
		//중간 기능이 빠진 경우 큐에서 중간부분 이후는 꺼내지 말기
		//수가 작은 순서대로 꺼내야 하니까 PriorityQueue사용
		//뒷기능이 먼저 개발되었을 경우 큐에 넣어두고
		//앞기능이 개발 완료되면 큐에서 빼내서 함께 배포(배포횟수+1)
		//큐에 들어가는 데이터는 각 기능의 인덱스 번호
		//아직 배포되면 안되는게 큐에서 나오는지 확인후 다시 집어넣기
		
		PriorityQueue<Integer> indexQue = new PriorityQueue<>(progresses.length);
		
//		Program[] developTime = new Program[progresses.length];
		int[] progressRate = Arrays.copyOf(progresses, progresses.length);
		
//		for(int i = 0; i < progresses.length; i++) {
//			int day = (100 - progresses[i]) %speeds[i];
//			
//		}
		
		//작업을 진행시키면서 끝난 작업(인덱스)은 큐에 집어넣음
		while(true) {
			boolean isAllEnd = true;
			
			for(int i = 0; i < progressRate.length; i++) {
				
				if(progressRate[i] >= 100) continue;
				
				progressRate[i] = progressRate[i] + speeds[i];
				
				if(progressRate[i] < 100) {
					isAllEnd = false;
				}else {
					progressRate[i] = 100;
					indexQue.offer(i);
				}
			}
			
			if(isAllEnd == true) {
				break;
			}
		}
		
		int nextOutIdx = 0;
		
		List<Integer> dayDeployList = new ArrayList<>();
		
		while(indexQue.isEmpty()) {
			
			int firtstProduct = indexQue.peek();
			
			if(firtstProduct != nextOutIdx) {
				
				int outQueIdx;
				int deployCnt = 0;
				
//				do {
//					outQueIdx = indexQue.poll();
//					nextOutIdx = outQueIdx + 1;
//					deployCnt++;
//				}while(outQueIdx <= firtstProduct);
				
				dayDeployList.add(deployCnt);
			}
		}

		int[] dayDeployArr = new int[dayDeployList.size()];
		int idx = 0;
		for(int num : dayDeployList) {
			dayDeployArr[idx++] = num;
		}
		
		return dayDeployArr;
	}

}

//class Program {// 중첩 클래스로 쓰면 Program타입으로 왜 배열 선언이 안되지?
//	private int priority;
//	private int developTime;
//	
//	public Program(int priority,int developTime) {
//		this.priority = priority;
//		this.developTime  = developTime;
//	}
//}
