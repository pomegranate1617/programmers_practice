package leve1.d260714;

import java.util.Arrays;

public class Exam71Re2 {//데이터 분석
	public static void main(String[] args) {

			int[][] data1 = {{1, 20300104, 100, 80}, 
							{2, 20300804, 847, 37}, 
							{3, 20300401, 10, 8}};
			String ext1 = "date";
			int val_ext1 = 20300501;
			String sort_by1 = "remain";
			System.out.println(Arrays.deepToString(solution(data1, ext1, val_ext1, sort_by1)));
			
			int[][] data2 = {{1,20400103, 20, 10},
							{2, 20301002, 50, 50},
							{3, 20421121, 10, 3}};
			String ext2 = "maximum";
			int val_ext2 = 50;
			String sort_by2 = "date";
			System.out.println(Arrays.deepToString(solution(data2, ext2, val_ext2, sort_by2)));
			
	}
		
	public static int[][] solution(int[][] data, String ext, int val_ext,String sort_by){
		//출력 :조건에 맞는 이차원 배열만 필터링하여 리턴
		//조건1 : ext속성의 원소값이 val_ext미만인 데이터 필터링
		//조건2 : 필터링 된 데이터를 sort_by속성의 원소값을 기준으로 오름차순 정렬
		//-> 속성의 값들이 int형이므로 int형기준으로 오름차순 정렬
		
		
		String[] element = {"code", "date", "maximum", "remain"};
		
		int filterIdx = -1;
		int ascIdx = -1;
		
		for(int i = 0; i < element.length; i++) {
			
			if(ext.equals(element[i])) filterIdx = i;
			if(sort_by.equals(element[i])) ascIdx = i;
		}
		
		//필터링
		int filterCnt = 0;
		
		for(int i = 0; i < data.length; i++) {
			
			if(data[i][filterIdx] < val_ext) {
				filterCnt++;
			}
		}
		
		
		int[][] filterArr = new int[filterCnt][data[0].length];
		int idx = 0;
		
		for(int i = 0; i < data.length; i++) {
			
			if(data[i][filterIdx] < val_ext) {
				filterArr[idx++] = data[i]; 
			}
		}
		
		//정렬
		for(int i = 0; i < filterArr.length; i++) {
			for(int j = i + 1; j < filterArr.length; j++) {
				if(filterArr[i][ascIdx] > filterArr[j][ascIdx]) {
					int[] temp = filterArr[i];
					filterArr[i] = filterArr[j];
					filterArr[j] = temp;
				}
			}
		}
		
		return filterArr;
	}
	
}
