package leve1.d260721;

import java.util.Arrays;

public class Exam76Re {//개인정보 수집 유효기간
	public static void main(String[] args) {
		
		String today1 = "2022.05.19";
		String[] terms1 = {"A 6", "B 12", "C 3"};
		String[] privacies1 = {"2021.05.02 A", "2021.07.01 B",
								"2022.02.19 C", "2022.02.20 C"};
//		String[] privacies1 = {"2022.02.19 C"};
		System.out.println(Arrays.toString(solution(today1, terms1, privacies1)));
		System.out.println("----------------------------------------------");
		
		String today2 = "2020.01.01";
		String[] terms2 = {"Z 3", "D 5"};
		String[] privacies2 = {"2019.01.01 D", "2019.11.15 Z", 
								"2019.08.02 D", "2019.07.01 D", 
								"2018.12.28 Z"};
		System.out.println(Arrays.toString(solution(today2, terms2, privacies2)));
		System.out.println("----------------------------------------------");
	}
	
	public static int[] solution(String today, String[] terms,String[] privacies) {
		//출력 : 파기 개인정보 번호 배열 오름차순 출력
		//YYYY.MM.DD
		//1달 = 28일 계산
		//문제 내용 : 약관종류를 찾아 날짜계산
		//계약 당일 포함 계산
		boolean[] isNotValid = new boolean[privacies.length];
		int disposalCnt = 0;
		
		
		String[] todayDateArr = today.split("\\.");
//		System.out.println("todayDataArr:" + Arrays.toString(todayDateArr));
		int todayYear = Integer.parseInt(todayDateArr[0]);
		int todayMonth = Integer.parseInt(todayDateArr[1]);
		int todayDay = Integer.parseInt(todayDateArr[2]);
//		System.out.println("오늘 날짜 : " + todayYear + todayMonth + todayDay);
		
		for(int i = 0; i < privacies.length; i++) {
			
			String[] personalArr = privacies[i].split(" ");
//			System.out.println("personalArr: " + Arrays.toString(personalArr));
//			System.out.println(personalArr[0]);
			String[] dateArr = personalArr[0].split("\\.");//.만 쓸 때는 앞에 \\붙여야함(정규표현식)
//			System.out.println("dateArr:" + Arrays.toString(dateArr));
			String contractType = personalArr[1];
			

			for(int j = 0; j < terms.length; j++) {
				
				if(terms[j].contains(contractType)) {
					
					String[] typeArr = terms[j].split(" ");
					int term = Integer.parseInt(typeArr[1]) * 28;
					
					
					int deleteYear = Integer.parseInt(dateArr[0]);
					int deleteMonth = Integer.parseInt(dateArr[1]);
					int deleteDay = Integer.parseInt(dateArr[2]) + term - 1;
					
					
					
					if(deleteDay > 28) {
						deleteMonth += deleteDay / 28;
						deleteDay = deleteDay % 28 + 1;
					}
					
					if(deleteMonth > 12) {
						deleteYear += deleteMonth / 12;
						deleteMonth = deleteMonth % 12 + 1;
					}
					
//					System.out.println("삭제 날짜 : " + deleteYear +  deleteMonth + deleteDay);
//					if(deleteYear <= todayYear && deleteMonth <= todayMonth && deleteDay <= todayDay ) {
//						isNotValid[i] = true;
//						disposalCnt++;
//					}
					System.out.println("" + deleteYear + deleteMonth + deleteDay);
					
					
					if(deleteYear < todayYear) {
						isNotValid[i] = true;
						disposalCnt++;
						break;
					}else if(deleteYear == todayYear) {
						if(deleteMonth < todayMonth) {
							isNotValid[i] = true;
							disposalCnt++;
							break;
						}else if(deleteMonth == todayMonth){
							if(deleteDay <= todayDay) {
								isNotValid[i] = true;
								disposalCnt++;
								break;
							}
						}
					}
					
				}
			}
		}
		
		
		
		int[] disposalId = new int[disposalCnt];
		int idx = 0;
		
		for(int i = 0; i < isNotValid.length; i++) {
			if(isNotValid[i] == true) {
				disposalId[idx++] = i + 1;
			}
		}
		
		return disposalId;
	}
}
