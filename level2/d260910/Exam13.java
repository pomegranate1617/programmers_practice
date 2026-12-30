package level2.d260910;

import java.util.Arrays;

public class Exam13 {
	 public static void main(String[] args) {
		 int[] people1 = {70, 50, 80, 50};
		 int limit1 = 100;
		 System.out.println(solution(people1, limit1));
		 
		 int[] people2 = {70, 80, 50};
		 int limit2 = 100;
		 System.out.println(solution(people2, limit2));
		 
		 int[] people3 = {50, 40, 60, 80, 60, 50, 70, 100};
		 int limit3 = 150;
		 System.out.println(solution(people3, limit3));
	 }
	 
	 public static int solution(int[] people, int limit) {
		 //무게 제한에 맞춰 사람들을 태울 경우 필요한 최소 구명보트의 갯수 리턴
		 
		 //생각1
		 //정렬필요
		 //구명보트에 최대한 무게가 딱 맞도록 사람이 탈 수 있어야 함...
		 //최대 2명 탑승가능
		 //최소 몸무게인 사람 + 최대 몸무게인 사람이 몸무게 제한을 넘지 않는가를 확인
		 //제한 안넘을 경우 맨앞 + 맨뒤 값으로 채워서 진행
		 //넘을 경우 큰 사람을 먼저 태워보내기
		 
		 //생각2 => 한 보트에 3명이상은 안태우므로 기각~
		 //같은 무게끼리 분류해 놓고 보트에 사람을 한명씩 태운 후 남은 무게에 들어 갈 수 있는 사람
		 //채워넣기
		 
		 Arrays.sort(people);
		 
		 int leftPointer = 0;
		 int rightPointer = people.length - 1;
		 int boatCnt = 0;
		 
		 while(leftPointer <= rightPointer) {
			 //남은 인원 중 몸무게가 가장 큰 사람과 가장 적은 사람을 보트에 같이 태울 수 있을 경우
			 if(people[leftPointer] + people[rightPointer] <= limit) {
				 leftPointer++;
				 rightPointer--;
			 }else {//아닌 경우 몸무게 가장 큰 사람만 보트에 태워보냄
				 rightPointer--;
			 }
			 boatCnt++;
		 }
		 
		 return boatCnt; 
	 }

}
