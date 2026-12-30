package leve1.d260706;

public class Exam65 {//유연근무제
	public static void main(String[] args) {
		int[] schedules1 = {700, 800, 1100};
		int[][] timelogs1 = {{710, 2359, 1050, 700, 650, 631, 659}, 
		                    {800, 801, 805, 800, 759, 810, 809}, 
		                    {1105, 1001, 1002, 600, 1059, 1001, 1100}};
		System.out.println(solution(schedules1,timelogs1,5));
		System.out.println("--------------------------------------");
		
		int[] schedules2 = {730, 855, 700, 720};
		int[][] timelogs2 = {{710, 700, 650, 735, 700, 931, 912},
		                     {908, 901, 805, 815, 800, 831, 835},
		                     {705, 701, 702, 705, 710, 710, 711},
		                     {707, 731, 859, 913, 934, 931, 905}};
		System.out.println(solution(schedules2, timelogs2,1));
		System.out.println("---------------------------------------");
		
		int[]schedules3 = {1030,920,900};
		int[][] timelogs3 = {{1320, 1430, 930, 830, 1011, 1003, 1000},
							 {1420, 1549, 920, 811, 1100, 1020, 930},
							 {1120, 1039, 929, 1222, 1349, 1123, 1239}};
		System.out.println(solution(schedules3, timelogs3, 6));
																		
	}
	public static int solution(int[] schedules, int[][] timelogs,int startday) {
		//출력 : 일주일동안(평일) 한번도 늦지 않은 직원 수
		//시각표시 : 시 * 100 + 분
		
		//설정시간 + 10분 까지는 용인
		//주말 출근 지각여부는 제외
		//시작 요일부터 일주일
		//timelogs의 1차원배열의 길이 = 7
		//1:월요일 7:일요일
		//참여인원(1000명이하,schedules)
		//출근시간은 아침6시~23시59분으로 제한
		
		//분이 60이상이면 1*100으로 변환하여 계산
		//1차원 배열 내부의 원소들의 순서에서 주말 위치를 찾아 계산에서 제외
		int scheduleIdx = 0;
		int allPassPersonCnt = 0;
		
		while(scheduleIdx < schedules.length) {
			
			int dayNum = startday;
			
			int standardTime = schedules[scheduleIdx];
			int hour = standardTime / 100;
			int minute = standardTime % 100;
			
			if(minute + 10 >= 60) {
				hour++;
				minute = minute + 10 - 60;
			}else {
				minute += 10;
			}
			
			int allowTime = hour * 100 + minute;
			boolean isPass = true;
			
			for(int i = 0; i < timelogs[0].length; i++) {
				
				if(dayNum != 6 && dayNum != 7) {
					
					int arrivalTime = timelogs[scheduleIdx][i];
					
					if(arrivalTime > allowTime) {
						isPass = false;
						break;
					}
				}
				
				dayNum ++;
				if(dayNum > 7) dayNum = 1;
			}
			scheduleIdx++;
			
			if(isPass == true) {
				allPassPersonCnt++;
			}
		}
		
		return allPassPersonCnt;			
	}
}
