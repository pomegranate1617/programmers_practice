package leve1.d260827;

import java.util.ArrayList;
import java.util.List;

public class Exam76Re2 {//개인정보 수집 유효기간
	public static void main(String[] args) {
		
	}
	public static int[] solution(String today, String[] terms, String[] privacies) {
		//1달 = 28일
		//약관종류확인 후 유효기간 확인하여 오늘 시점보다 앞선 날짜는 폐기
		//약관종류는 공백으로 분류
		//날짜는 .으로 분류 =>약관종류먼저 공백으로 분류 후 날짜 분리
		
		List<Integer> delPrivacyList = new ArrayList<>();//정답 넣을 리스트
		
		//오늘 날짜 분리
		String[] todayArr = today.split(".");
		int todayYear = Integer.parseInt(todayArr[0]);
		int todayMonth = Integer.parseInt(todayArr[1]);
		int todayDay = Integer.parseInt(todayArr[2]);
		
		for(int i = 0; i < privacies.length; i++) {
			
			String[] splitArr = privacies[i].split(" ");
			
			//약관종류분리
			String contractSort = splitArr[1];
			
			//날짜 분리
			String[] dateArr = splitArr[0].split(".");
			int startYear = Integer.parseInt(dateArr[0]);
			int startMonth = Integer.parseInt(dateArr[1]);
			int startDay = Integer.parseInt(dateArr[2]);
			
			for(int j = 0; j < terms.length; j++) {
				
				String contract = terms[i];
				
				if(!terms[i].contains(contractSort)){
					continue;
				}
				
				String[] contractArr = terms[i].split(" ");
				int contractMonth = Integer.parseInt(contractArr[1]);
				
				//계약 종료일 계산
				int endDay = (startDay - 1) + contractMonth * 28;
				
				if(endDay > 28) {
					endDay = endDay % 28;
					if(endDay == 0) endDay = 28;
				}
				
				int endMonth = startMonth + (endDay / 28);
				
				if(endMonth > 12) {
					endMonth =  endMonth % 12;
					if(endMonth == 0) endMonth = 12;
				}
				
				int endYear = startYear + (endMonth / 12);
				
				//오늘 날짜와 비교해 파기여부 결정
				if(endYear < todayYear) {
					delPrivacyList.add(i + 1);
					continue;
				}
				
				//연도가 같거나 크거나에 따라 달라짐
				if(endMonth < todayMonth) {
					delPrivacyList.add(i + 1);
					continue;
				}
				
				//달이 같거나 크거나에 따라 달라짐
				if(endDay < todayDay) {
					delPrivacyList.add(i + 1);
					continue;
				}
				
				
			}
		}
		
		
		
	}
}
