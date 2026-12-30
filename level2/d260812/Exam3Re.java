//package level2.d260812;
//
//import java.util.Arrays;
//
//public class Exam3Re {//기능개발
//	public static void main(String[] args) {
//		
//
//		int[] progresses1 = {93,30,55};
//		int[] speeds1 = {1,30,5};
//		System.out.println(Arrays.toString(solution(progresses1, speeds1)));
//		System.out.println("-------------------------------------------");
//		
//		int[] progresses2 = {95, 90, 99, 99, 80, 99};
//		int[] speeds2 = {1, 1, 1, 1, 1, 1};
//		System.out.println(Arrays.toString(solution(progresses2, speeds2)));
//	}
//	
//	public int[] solution(int[] progresses, int[] speeds) {
//		//개발속도는 모두 다름
//		//앞기능 먼저 배포되어야 뒷기능도 배포가능
//		//하루에 한번 배포
//		
//		int[] developTime = new int[progresses.length];
//		
//		for(int i = 0; i < progresses.length; i++) {
//			
//			int day = (100 - progresses[i]) % speeds[i];
//			developTime[i] = day;
//		}
//		
//	}
//}
